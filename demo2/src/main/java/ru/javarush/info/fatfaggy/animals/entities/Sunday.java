package ru.javarush.info.fatfaggy.animals.entities;

public class Sunday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Sunday.class.getSimpleName().toLowerCase();
    }
}
