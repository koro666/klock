package net.kzxiv.klock;

import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.view.*;

public class KlockView extends View
{
	private Typeface m_font;
	private Paint m_paint;

	public KlockView(Context context)
	{
		super(context);
	}

	@Override
	protected void onConfigurationChanged(Configuration newConfig)
	{
		super.onConfigurationChanged(newConfig);
		m_paint = null;
	}

	public void startAnimation()
	{
		// TODO:
	}

	public void stopAnimation()
	{
		// TODO:
	}

	@Override
	protected void onDraw(Canvas canvas)
	{
		super.onDraw(canvas);

		var width = getWidth();
		var height = getHeight();

		if (width <= 0 || height <= 0)
			return;

		if (m_font == null)
			m_font = getResources().getFont(R.font.dseg7);

		if (m_paint == null)
		{
			var paint = new Paint();
			paint.setFlags(Paint.ANTI_ALIAS_FLAG | Paint.LINEAR_TEXT_FLAG);
			paint.setColor(Color.GREEN);
			paint.setTypeface(m_font);
			paint.setTextAlign(Paint.Align.CENTER);
			m_paint = paint;
		}

		var text = "12:34:56";

		m_paint.setTextSize(height);
		m_paint.setTextScaleX(1.0f);

		var measure = m_paint.measureText(text);
		if (measure > width)
			m_paint.setTextScaleX(width / measure);

		canvas.drawColor(Color.BLACK);
		canvas.drawText(text, width / 2, height, m_paint);
	}
}
