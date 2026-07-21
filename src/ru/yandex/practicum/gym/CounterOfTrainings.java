package ru.yandex.practicum.gym;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private final Coach coach;
    private int count;

    public CounterOfTrainings(Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getCount() {
        return count;
    }

    public void incrementCount() {
        this.count += 1;
    }

    @Override
    public int compareTo(CounterOfTrainings o) {
        int result = Integer.compare(o.getCount(), this.getCount());
        if (result != 0) {
            return result;
        }

        result = this.coach.getSurname().compareTo(o.coach.getSurname());
        if (result != 0) {
            return result;
        }

        result = this.coach.getName().compareTo(o.coach.getName());
        if (result != 0) {
            return result;
        }

        return this.coach.getMiddleName().compareTo(o.coach.getMiddleName());
    }
}
