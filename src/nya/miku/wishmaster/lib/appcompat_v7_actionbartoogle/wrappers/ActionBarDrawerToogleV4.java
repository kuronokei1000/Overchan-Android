package nya.miku.wishmaster.lib.appcompat_v7_actionbartoogle.wrappers;

import android.app.Activity;
import android.app.ActionBar;
import androidx.drawerlayout.widget.DrawerLayout;
import nya.miku.wishmaster.lib.appcompat_v7_actionbartoogle.ActionBarDrawerToggle;

@SuppressWarnings("deprecation")
public class ActionBarDrawerToogleV4 extends ActionBarDrawerToggle implements ActionBarDrawerToogleCompat {
    public ActionBarDrawerToogleV4(
            Activity activity, DrawerLayout drawerLayout, int drawerImageRes, int openDrawerContentDescRes, int closeDrawerContentDescRes) {
        super(activity, drawerLayout, openDrawerContentDescRes, closeDrawerContentDescRes);
        setDrawerIndicatorEnabled(true);
    }
}
