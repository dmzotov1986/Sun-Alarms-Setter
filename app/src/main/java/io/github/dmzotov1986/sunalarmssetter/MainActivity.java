package io.github.dmzotov1986.sunalarmssetter;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import java.util.Calendar;
import com.luckycatlabs.sunrisesunset.SunriseSunsetCalculator;
import com.luckycatlabs.sunrisesunset.dto.Location;

public class MainActivity extends Activity {
  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    TextView data_text = findViewById(R.id.data_text);
    Location location = new Location("39.9522222", "-75.1641667");
    SunriseSunsetCalculator calculator = new SunriseSunsetCalculator(location, "America/New_York");
    String officialSunrise = calculator.getOfficialSunriseForDate(Calendar.getInstance());
    Calendar officialSunset = calculator.getOfficialSunsetCalendarForDate(Calendar.getInstance());
    data_text.setText(officialSunrise);
  }
  static void ensureData(){
    
  }
}
