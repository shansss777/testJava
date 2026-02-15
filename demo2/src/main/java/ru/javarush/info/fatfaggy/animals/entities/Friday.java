package ru.javarush.info.fatfaggy.animals.entities;

public class Friday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Friday.class.getSimpleName().toLowerCase();
    }
}
