package net.kzxiv.klock;

import android.app.*;
import android.os.*;
import android.view.*;

public class KlockActivity extends Activity
{
	@Override
	protected void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);

		var view = new KlockView(this);
		setContentView(view);

		var window = getWindow();
		window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

		var controller = window.getInsetsController();
		controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
		controller.hide(WindowInsets.Type.systemBars());
	}
}
