package org.telegram.ui.Opexgram;
import java.util.Objects;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class up2 extends qp2 {
    public final Serializable a;

    public up2(Boolean bool) {
        Objects.requireNonNull(bool);
        this.a = bool;
    }

    public static boolean k(up2 up2Var) {
        Serializable serializable = up2Var.a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || up2.class != obj.getClass()) {
            return false;
        }
        up2 up2Var = (up2) obj;
        Serializable serializable = up2Var.a;
        boolean k = k(this);
        Serializable serializable2 = this.a;
        if (k && k(up2Var)) {
            return ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) ? g().equals(up2Var.g()) : i().longValue() == up2Var.i().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : lx8.b(j())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : lx8.b(up2Var.j())) == 0;
        }
        double doubleValue = serializable2 instanceof Number ? i().doubleValue() : Double.parseDouble(j());
        double doubleValue2 = serializable instanceof Number ? up2Var.i().doubleValue() : Double.parseDouble(up2Var.j());
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public final BigInteger g() {
        Serializable serializable = this.a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (k(this)) {
            return BigInteger.valueOf(i().longValue());
        }
        String j = j();
        lx8.a(j);
        return new BigInteger(j);
    }

    public final int hashCode() {
        long doubleToLongBits;
        if (k(this)) {
            doubleToLongBits = i().longValue();
        } else {
            Serializable serializable = this.a;
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(i().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final Number i() {
        Serializable serializable = this.a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new st2((String) serializable);
        }
        c37.b("Primitive is neither a number nor a string");
        return null;
    }

    public final String j() {
        Serializable serializable = this.a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return i().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public up2(Number number) {
        Objects.requireNonNull(number);
        this.a = number;
    }

    public up2(String str) {
        Objects.requireNonNull(str);
        this.a = str;
    }
}
