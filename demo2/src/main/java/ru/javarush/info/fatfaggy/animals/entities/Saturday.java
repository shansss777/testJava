package ru.javarush.info.fatfaggy.animals.entities;

public class Saturday implements WeekDay {
    @Override
    public String getWeekDayName() {
        return Saturday.class.getSimpleName().toLowerCase();
    }
}
