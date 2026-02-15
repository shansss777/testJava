package ru.javarush.info.fatfaggy.animals.entities;

public class Tuesday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Tuesday.class.getSimpleName().toLowerCase();
    }
}
