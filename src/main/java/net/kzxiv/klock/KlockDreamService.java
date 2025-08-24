package net.kzxiv.klock;

import android.service.dreams.*;

public class KlockDreamService extends DreamService
{
	private KlockView m_view;

	@Override
	public void onAttachedToWindow()
	{
		super.onAttachedToWindow();

		setInteractive(false);
		setFullscreen(true);

		m_view = new KlockView(this);
		setContentView(m_view);
	}

	@Override
	public void onDreamingStarted()
	{
		super.onDreamingStarted();
		m_view.startAnimation();
	}

	@Override
	public void onDreamingStopped()
	{
		m_view.stopAnimation();
		super.onDreamingStopped();
	}
}
