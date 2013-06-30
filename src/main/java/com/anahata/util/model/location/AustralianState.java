package com.anahata.util.model.location;

import com.google.code.geocoder.model.LatLng;
import com.google.code.geocoder.model.LatLngBounds;
import lombok.Getter;

/**
 * Australian state details.
 *
 * @author Robert Nagajek <robert@anahata-it.com.au>
 * @author Pablo Rodriguez <pablo@anahata-it.com.au>
 */
@Getter
public enum AustralianState {
    ACT(new LatLng("-35.47346790", "149.01236790"), new LatLng("-35.92053070", "148.76409710"), new LatLng(
    "-35.12451280", "149.39928480")),
    NSW(new LatLng("-31.25321830", "146.9210990"), new LatLng("-37.50503180", "140.99921230"), new LatLng("-28.1561920",
    "153.63867380")),
    NT(new LatLng("-19.49141080", "132.55096030"), new LatLng("-26.01686980", "129.00042440"), new LatLng("-10.965880",
    "137.99900920")),
    QLD(new LatLng("-20.91757380", "142.70279560"), new LatLng("-29.17858760", "137.99457480"), new LatLng(
    "-9.929729999999999", "153.5517990")),
    SA(new LatLng("-30.00023150", "136.20915470"), new LatLng("-38.061210", "129.00051620"), new LatLng("-25.9963920",
    "141.00288040")),
    TAS(new LatLng("-41.36504190", "146.62849050"), new LatLng("-43.742980", "143.81834610"), new LatLng("-39.43732170",
    "148.49876010")),
    VIC(new LatLng("-37.47130770", "144.78515310"), new LatLng("-39.20151990", "140.96247730"), new LatLng(
    "-33.98105070", "149.97546970")),
    WA(new LatLng("-27.67281680", "121.62830980"), new LatLng("-35.19010", "112.921510"), new LatLng("-13.68949010",
    "129.00259790"));

    private AustralianState(LatLng center, LatLng southWest, LatLng northEast) {
        this.geoCenter = center;
        this.geoViewPort = new LatLngBounds(southWest, northEast);
    }

    private LatLng geoCenter;

    private LatLngBounds geoViewPort;
}
