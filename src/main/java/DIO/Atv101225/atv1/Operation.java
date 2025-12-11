package DIO.Atv101225.atv1;

import java.util.stream.LongStream;
import java.util.stream.Stream;

public enum Operation {

    SUM(n -> LongStream.of(n).reduce(0, Long::sum), "+"),
    SUBTRACTION(n -> LongStream.of(n).reduce(0, (n1, n2) -> n1 - n2) , "-");

    private final Calculate calculate;
    private final String symbol;

    Operation(final Calculate calculate, final String symbol) {
        this.calculate = calculate;
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public Calculate getCalculate(){
        return calculate;
    }

}
