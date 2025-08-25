package net.kzxiv.klock;

import android.app.*;
import android.content.*;
import android.os.*;
import android.view.*;

public class KlockActivity extends Activity implements View.OnLongClickListener
{
	private KlockView m_view;

	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);

		m_view = new KlockView(this);
		m_view.setOnLongClickListener(this);
		setContentView(m_view);

		var window = getWindow();
		window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

		var controller = window.getInsetsController();
		controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
		controller.hide(WindowInsets.Type.systemBars());
	}

	@Override
	protected void onResume()
	{
		super.onResume();
		m_view.reloadPreferences();
		m_view.startAnimation();
	}

	@Override
	protected void onPause()
	{
		m_view.stopAnimation();
		super.onPause();
	}

	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event)
	{
		if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER)
		{
			event.startTracking();
			return true;
		}

		return super.onKeyDown(keyCode, event);
	}

	@Override
	public boolean onKeyLongPress(int keyCode, KeyEvent event)
	{
		if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER)
		{
			var intent = new Intent(this, ConfigurationActivity.class);
			startActivity(intent);
			return true;
		}

		return super.onKeyLongPress(keyCode, event);
	}

	@Override
	public boolean onLongClick(View v)
	{
		var intent = new Intent(this, ConfigurationActivity.class);
		startActivity(intent);
		return true;
	}

	@Override
	public boolean onLongClickUseDefaultHapticFeedback(View v)
	{
		return false;
	}
}
