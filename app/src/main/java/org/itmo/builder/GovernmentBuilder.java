package org.itmo.builder;

import org.itmo.collection.City.Government;
import org.itmo.utility.Console;
import org.itmo.utils.InputFormat;
import java.util.Arrays;

public class GovernmentBuilder extends Builder {
    public GovernmentBuilder(Console console, InputFormat inputFormat) {
        super(console, inputFormat);
    }

    @Override
    public Government build() {
        while (true) {
            String input = readLine("Введите тип правительства " +
                    Arrays.toString(Government.values()) + ": ");
            try {
                return Government.valueOf(input.toUpperCase());
            } catch (IllegalArgumentException e) {
                console.printError("Некорректный тип правительства");
                if (inputFormat == InputFormat.FILE) System.exit(0);
            }
        }
    }
}