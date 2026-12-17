package com.example.mobileapplicationproject;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
public class LocationHelper {

    private LocationManager locationManager;
    public LocationHelper(Context context) {
        locationManager = (LocationManager)
                context.getSystemService(Context.LOCATION_SERVICE);
    }
    public Location getCurrentLocation(Activity activity) {
        if (ActivityCompat.checkSelfPermission(
                activity,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(
                activity,
                Manifest.permission.ACCESS_COARSE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED) {

            return null;
        }

        Location location = null;

        if (ActivityCompat.checkSelfPermission(
                activity,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED) {
            location = locationManager.getLastKnownLocation(
                    LocationManager.GPS_PROVIDER
            );
        }

        if (location == null
                && locationManager.getAllProviders().contains(LocationManager.NETWORK_PROVIDER)) {
            location = locationManager.getLastKnownLocation(
                    LocationManager.NETWORK_PROVIDER
            );
        }

        return location;
    }
}