package org.maax123123;

import java.math.BigInteger;

public class Converter {

    public static BigInteger convert(long i, long val) {
        i--;
        BigInteger ret = BigInteger.ONE;
        BigInteger base = BigInteger.valueOf(1024);

        for (int j = 0; j < i; j++) {
            ret = ret.multiply(base);
        }

        return ret.multiply(BigInteger.valueOf(val));
    }
}
