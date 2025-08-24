package net.kzxiv.klock;

import android.service.dreams.*;

public class KlockDreamService extends DreamService
{
	@Override
	public void onAttachedToWindow()
	{
		super.onAttachedToWindow();
		setContentView(new KlockView(this));
	}
}
