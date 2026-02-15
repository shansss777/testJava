package ru.javarush.info.fatfaggy.animals.entities;

public class Wednesday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Wednesday.class.getSimpleName().toLowerCase();
    }
}
