package net.kzxiv.klock;

import android.content.*;
import android.content.res.*;
import android.graphics.*;
import android.preference.*;

public class KlockPreferences
{
	public final int color;
	public final boolean military;
	public final boolean seconds;
	public final boolean blink;
	public final long blinktime;
	public final int halign;
	public final int valign;
	public final float padding;
	public final float scale;

	public KlockPreferences(Context context)
	{
		PreferenceManager.setDefaultValues(context, R.xml.preferences, false);
		var prefs = PreferenceManager.getDefaultSharedPreferences(context);
		var res = context.getResources();

		color = parseColor(prefs.getString(res.getString(R.string.key_color), ""));
		military = prefs.getBoolean(res.getString(R.string.key_military), false);
		seconds = prefs.getBoolean(res.getString(R.string.key_seconds), false);
		blink = prefs.getBoolean(res.getString(R.string.key_blink), false);
		blinktime = parseLong(prefs.getString(res.getString(R.string.key_blink_time), ""));
		halign = parseHAlign(res, prefs.getString(res.getString(R.string.key_halign), ""));
		valign = parseVAlign(res, prefs.getString(res.getString(R.string.key_valign), ""));
		padding = parseFloat(prefs.getString(res.getString(R.string.key_padding), ""));
		scale = parseFloat(prefs.getString(res.getString(R.string.key_scale), ""));
	}

	private static int parseColor(String value)
	{
		try { return Color.parseColor(value); }
		catch (IllegalArgumentException ex) { return Color.WHITE; }
		catch (StringIndexOutOfBoundsException ex) { return Color.WHITE; }
	}

	private static float parseFloat(String value)
	{
		try { return Float.parseFloat(value); }
		catch (NumberFormatException ex) { return 0.0f; }
	}

	private static long parseLong(String value)
	{
		try { return Long.parseLong(value); }
		catch (NumberFormatException ex) { return 0L; }
	}

	private static int parseHAlign(Resources resources, String value)
	{
		if (resources.getString(R.string.key_align_left).equals(value))
			return -1;
		else if (resources.getString(R.string.key_align_center).equals(value))
			return 0;
		else if (resources.getString(R.string.key_align_right).equals(value))
			return 1;
		else
			return 0;
	}

	private static int parseVAlign(Resources resources, String value)
	{
		if (resources.getString(R.string.key_align_top).equals(value))
			return -1;
		else if (resources.getString(R.string.key_align_center).equals(value))
			return 0;
		else if (resources.getString(R.string.key_align_bottom).equals(value))
			return 1;
		else
			return 0;
	}
}
