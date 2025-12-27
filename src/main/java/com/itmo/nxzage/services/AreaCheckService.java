package com.itmo.nxzage.services;

public class AreaCheckService {
    public boolean checkHit(double x, double y, double r) {
        if (r <= 0) {
            return false;
        }

        boolean isQuarterCircleHit = (x >= 0 && y >= 0) && (x * x + y * y <= (r / 2.0) * (r / 2.0));
        boolean isRectangleHit = (x >= 0 && x <= r) && (y <= 0 && y >= -r / 2.0);
        boolean isTriangleHit = (x <= 0 && y <= 0) && (x + 2.0 * y >= -r);

        return isQuarterCircleHit || isRectangleHit || isTriangleHit;
    }
}
