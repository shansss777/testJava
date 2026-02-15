package ru.javarush.info.fatfaggy.animals.entities;

public class Monday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Monday.class.getSimpleName().toLowerCase();
    }
}
