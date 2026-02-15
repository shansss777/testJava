package ru.javarush.info.fatfaggy.animals.entities;

public class Thursday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Thursday.class.getSimpleName().toLowerCase();
    }
}
