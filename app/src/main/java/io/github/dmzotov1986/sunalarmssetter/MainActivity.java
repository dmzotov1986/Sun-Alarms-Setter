package io.github.dmzotov1986.sunalarmssetter;

import android.app.Activity;
import android.location.Location;
import android.os.Bundle;
import android.widget.TextView;
import com.luckycatlabs.sunrisesunset.SunriseSunsetCalculator;
import java.util.Calendar;

public class MainActivity extends Activity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    TextView central_text = findViewById(R.string.central_text);
    Location location = new Location("39.9522222", "-75.1641667");
    SunriseSunsetCalculator calculator = new SunriseSunsetCalculator(location, "America/New_York");
    String officialSunrise = calculator.getOfficialSunriseForDate(Calendar.getInstance());
    Calendar officialSunset = calculator.getOfficialSunsetCalendarForDate(Calendar.getInstance());
    central_text.setText(officialSunrise);
  }
}
