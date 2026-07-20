package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {
    private final HashMap<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay timeOfDay = trainingSession.getTimeOfDay();

        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionTreeMap = timetable.get(day);

        List<TrainingSession> trainingSessions = trainingSessionTreeMap.computeIfAbsent(
                timeOfDay, k -> new ArrayList<>()
        );

        trainingSessions.add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionTreeMap = timetable.get(dayOfWeek);

        List<TrainingSession> trainingSessions = trainingSessionTreeMap.get(timeOfDay);

        return Objects.requireNonNullElse(trainingSessions, Collections.emptyList());
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, CounterOfTrainings> coachCounters = new HashMap<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> daySchedule : timetable.values()) {
            for (List<TrainingSession> sessions : daySchedule.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();

                    CounterOfTrainings counter = coachCounters.get(coach);

                    if (counter == null) {
                        counter = new CounterOfTrainings(coach, 1);
                        coachCounters.put(coach, counter);
                    } else {
                        counter.incrementCount();
                    }
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>(coachCounters.values());
        Collections.sort(result);

        return result;
    }
}
