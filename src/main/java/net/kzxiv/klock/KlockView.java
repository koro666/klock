package net.kzxiv.klock;

import android.content.*;
import android.graphics.*;
import android.util.*;
import android.view.*;

import java.text.*;
import java.util.*;

public class KlockView extends View implements Runnable
{
	private static final String TAG = "KlockView";

	private KlockPreferences m_preferences;
	private SimpleDateFormat m_format;
	private int m_animated;
	private boolean m_queued;
	private Typeface m_font;
	private Paint m_paint;

	public KlockView(Context context)
	{
		super(context);
	}

	public void run()
	{
		m_queued = false;
		if (m_animated > 0)
			invalidate();
	}

	public void reloadPreferences()
	{
		m_preferences = null;
		m_format = null;
		m_paint = null;
		invalidate();
	}

	public void startAnimation()
	{
		if (++m_animated != 1)
			return;

		Log.d(TAG, "Starting animation.");

		if (m_queued)
			return;

		var handler = getHandler();
		if (handler == null)
			return;

		if (m_preferences == null)
			m_preferences = new KlockPreferences(getContext());

		var delay = getAnimationDelay(Calendar.getInstance().getTimeInMillis());

		m_queued = true;
		handler.postDelayed(this, delay);
	}

	public void stopAnimation()
	{
		if (--m_animated != 0)
			return;

		Log.d(TAG, "Stopping animation.");

		if (!m_queued)
			return;

		getHandler().removeCallbacks(this);
		m_queued = false;
	}

	private long getAnimationDelay(long time)
	{
		// TODO:
		return 100;
	}

	@Override
	protected void onDraw(Canvas canvas)
	{
		super.onDraw(canvas);

		var width = getWidth();
		var height = getHeight();

		if (width <= 0 || height <= 0)
			return;

		if (m_preferences == null)
			m_preferences = new KlockPreferences(getContext());

		if (m_format == null)
		{
			var format = m_preferences.military ?
				(m_preferences.seconds ? "HH:mm:ss" : "HH:mm") :
				(m_preferences.seconds ? "hh:mm:ss" : "hh:mm");

			m_format = new SimpleDateFormat(format);
		}

		if (m_font == null)
			m_font = getResources().getFont(R.font.dseg7);

		if (m_paint == null)
		{
			var paint = new Paint();
			paint.setFlags(Paint.ANTI_ALIAS_FLAG | Paint.LINEAR_TEXT_FLAG);
			paint.setColor(m_preferences.color);
			paint.setTypeface(m_font);
			paint.setTextAlign(Paint.Align.LEFT);
			m_paint = paint;
		}

		var calendar = Calendar.getInstance();
		var timeMs = calendar.getTimeInMillis();
		var date = new Date(timeMs);

		var text = m_format.format(date);
		if (m_preferences.blink && m_preferences.blinktime > 0 &&
			((timeMs / m_preferences.blinktime) & 1L) != 0L)
			text = text.replace(':', ' ');

		m_paint.setTextSize(height);
		m_paint.setTextScaleX(1.0f);

		var measure = m_paint.measureText(text);
		if (measure > width)
			m_paint.setTextScaleX(width / measure);

		canvas.drawColor(Color.BLACK);
		canvas.drawText(text, 0, height, m_paint);

		if (m_animated <= 0 || m_queued)
			return;

		var handler = getHandler();
		if (handler == null)
			return;

		var delay = getAnimationDelay(timeMs);

		m_queued = true;
		handler.postDelayed(this, delay);
	}
}
