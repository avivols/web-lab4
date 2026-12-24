package web;

import java.math.BigDecimal;

public class AreaChecker {
    private static final BigDecimal TWO = new BigDecimal("2");

    public boolean isInArea(BigDecimal x, BigDecimal y, BigDecimal r){
        return isInRectangle(x, y, r) || isInTriangle(x, y, r) || isInSector(x, y, r);
    }

    public boolean isInRectangle(BigDecimal x, BigDecimal y, BigDecimal r){
        return x.signum()<=0 &&
                x.compareTo(r.negate()) >= 0 &&
                y.signum() <= 0 &&
                y.multiply(TWO).compareTo(r.negate()) >= 0;
    }

    public boolean isInSector(BigDecimal x, BigDecimal y, BigDecimal r){
        return x.signum() >= 0 &&
                y.signum() >= 0 &&
                x.pow(2).add(y.pow(2)).compareTo(r.pow(2)) <= 0;
    }

    private boolean isInTriangle(BigDecimal x, BigDecimal y, BigDecimal r){
        return x.signum() >= 0
                && y.signum() <= 0
                && y.compareTo(x.multiply(TWO).subtract(r)) >= 0;
    }


}
