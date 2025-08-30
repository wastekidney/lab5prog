package org.itmo.commands;

import org.itmo.builder.CityBuilder;
import org.itmo.collection.City.City;
import org.itmo.exceptions.BuildObjectException;
import org.itmo.managers.CollectionManager;
import org.itmo.utility.Console;
import org.itmo.utils.InputFormat;

/**
 * Команда для добавления города, если он меньше минимального в коллекции
 */
public class AddIfMinCommand extends Command {
    private final Console console;
    private final CollectionManager collectionManager;

    public AddIfMinCommand(CollectionManager collectionManager) {
        super("add_if_min", "добавить новый город, если он меньше минимального в коллекции");
        this.collectionManager = collectionManager;
        this.console = collectionManager.getConsole();
    }

    @Override
    public void execute(String[] args) {
        try {
            console.println("* Создание нового города для сравнения:");
            City newCity = new CityBuilder(console, InputFormat.CONSOLE).build();

            if (!newCity.isValid()) {
                console.printError("Поля города не валидны!");
            }

            City minCity = collectionManager.findMin();

            if (minCity != null && newCity.compareTo(minCity) >= 0) {
                console.println("Город не добавлен: не является минимальным в коллекции");
            }

            collectionManager.add(newCity);
            console.printSuccess("Город успешно добавлен! ID: " + newCity.getId());

        } catch (BuildObjectException e) {
            console.printError("Ошибка при создании города: " + e.getMessage());
        }
    }
}