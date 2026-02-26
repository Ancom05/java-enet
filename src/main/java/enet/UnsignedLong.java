package enet;

import java.math.BigInteger;

public class UnsignedLong {
    private BigInteger value;

    public UnsignedLong() {
        value = BigInteger.valueOf(0);
    }

    public UnsignedLong(long initialValue) {
        if (initialValue<0) {
            throw new IllegalArgumentException("UnsignedLong has been initialized with a negative value");
        }
    }

    public UnsignedLong(BigInteger initialValue) {
        if (initialValue.compareTo(BigInteger.ZERO)<0) {
            throw new IllegalArgumentException("UnsignedLong has been initialized with a negative value");
        }
    }

    public void add(long value) {
        this.value = this.value.add(BigInteger.valueOf(value));
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on add"); //TODO: also check overflow
    }

    public void add(BigInteger value) {
        this.value = this.value.add(value);
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on add");
    }

    public void add(UnsignedLong value) {
        this.value = this.value.add(value.value);
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on add");
    }

    public void mul(long value) {
        this.value = this.value.multiply(BigInteger.valueOf(value));
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on mul"); //TODO: also check overflow
    }

    public void mul(BigInteger value) {
        this.value = this.value.multiply(value);
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on mul");
    }

    public void mul(UnsignedLong value) {
        this.value = this.value.multiply(value.value);
        if (this.value.compareTo(BigInteger.ZERO)<0) throw new IllegalArgumentException("Underflow with UnsignedLong on mul");
    }

}
