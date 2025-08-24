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
		//Log.d(TAG, String.format("First update in %dms.", delay));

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

		var handler = getHandler();
		if (handler != null)
			handler.removeCallbacks(this);

		m_queued = false;
	}

	private long getAnimationDelay(long time)
	{
		var delay0 = getAnimationDelay(time, m_preferences.seconds ? 1000L : 60000L);
		if (!m_preferences.blink)
			return delay0;

		var delay1 = getAnimationDelay(time, m_preferences.blinktime);
		return Math.min(delay0, delay1);
	}

	private static long getAnimationDelay(long time, long tick)
	{
		return tick - (time % tick);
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

		var padding = m_preferences.padding * getResources().getDisplayMetrics().density;
		var uwidth = width - padding * 2.0f;
		var uheight = height - padding * 2.0f;

		if (uwidth <= 0.0f || uheight <= 0.0f)
			return;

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

		float size = uheight;
		m_paint.setTextSize(size);

		var theight = m_paint.descent() - m_paint.ascent();
		var twidth = m_paint.measureText(text);

		var hratio = theight > uheight ? uheight / theight : 1.0f;
		var wratio = twidth > uwidth ? uwidth / twidth : 1.0f;
		var ratio = Math.min(hratio, wratio) * m_preferences.scale;

		if (ratio != 1.0f)
		{
			size *= ratio;
			m_paint.setTextSize(size);
			theight = m_paint.descent() - m_paint.ascent();
			twidth = m_paint.measureText(text);
		}

		float x;
		if (m_preferences.halign < 0)
			x = padding;
		else if (m_preferences.halign > 0)
			x = width - padding - twidth;
		else
			x = (width - twidth) * 0.5f;

		float y;
		if (m_preferences.valign < 0)
			y = padding;
		else if (m_preferences.valign > 0)
			y = height - padding - theight;
		else
			y = (height - theight) * 0.5f;

		y -= m_paint.ascent();

		canvas.drawColor(Color.BLACK);
		canvas.drawText(text, x, y, m_paint);

		if (m_animated <= 0 || m_queued)
			return;

		var handler = getHandler();
		if (handler == null)
			return;

		var delay = getAnimationDelay(timeMs);
		//Log.d(TAG, String.format("Next update in %dms.", delay));

		m_queued = true;
		handler.postDelayed(this, delay);
	}
}
