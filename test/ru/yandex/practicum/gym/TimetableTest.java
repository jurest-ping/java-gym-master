package ru.yandex.practicum.gym;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.*;

public class TimetableTest {
    Timetable timetable;

    @BeforeEach
    void beforeEach() {
        timetable = new Timetable();
    }

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        //Проверить, что за вторник не вернулось занятий
        assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY).size());
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        TreeMap<TimeOfDay, List<TrainingSession>> thursday = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);

        assertEquals(2, thursday.size());

        Iterator<TimeOfDay> iterator = thursday.navigableKeySet().iterator();

        assertEquals(new TimeOfDay(13, 0), iterator.next());
        assertEquals(new TimeOfDay(20, 0), iterator.next());
        
        // Проверить, что за вторник не вернулось занятий
        assertEquals(0, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        assertEquals(
                1,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(13, 0)).size()
        );
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        assertEquals(
                0,
                timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, new TimeOfDay(14, 0)).size()
        );
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeMultipleSessions() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group yoga = new Group("Йога", Age.ADULT, 60);
        Group pilates = new Group("Пилатес", Age.ADULT, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(yoga, coach,
                        DayOfWeek.MONDAY, new TimeOfDay(18, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(pilates, coach,
                        DayOfWeek.MONDAY, new TimeOfDay(18, 0)));

        assertEquals(
                2,
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0)
                ).size()
        );
    }

    @Test
    void testGetTrainingSessionsForDayAndTimeDifferentDay() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Йога", Age.ADULT, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(
                        group, coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(18, 0)
                )
        );

        assertTrue(timetable.getTrainingSessionsForDayAndTime(
                    DayOfWeek.TUESDAY,
                    new TimeOfDay(18, 0)
                ).isEmpty()
        );
    }

    @Test
    void testAddTrainingSessionsAtDifferentTimes() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Йога", Age.ADULT, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach,
                DayOfWeek.FRIDAY,
                new TimeOfDay(10, 0)
        ));

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach,
                DayOfWeek.FRIDAY,
                new TimeOfDay(18, 0)
        ));

        assertEquals(
                2,
                timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY).size()
        );

        assertEquals(
                1,
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.FRIDAY,
                        new TimeOfDay(10, 0)
                ).size()
        );

        assertEquals(
                1,
                timetable.getTrainingSessionsForDayAndTime(
                        DayOfWeek.FRIDAY,
                        new TimeOfDay(18, 0)
                ).size()
        );
    }

    @Test
    void testGetCountByCoachesSingleCoach() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(
                new TrainingSession(group, coach,
                        DayOfWeek.MONDAY,
                        new TimeOfDay(13, 0)));

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(1, result.size());
        assertEquals(coach, result.getFirst().getCoach());
        assertEquals(1, result.getFirst().getCount());
    }

    @Test
    void testGetCountByCoachesSeveralTrainings() {
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach,
                DayOfWeek.MONDAY,
                new TimeOfDay(13, 0))
        );

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach,
                DayOfWeek.WEDNESDAY,
                new TimeOfDay(13, 0))
        );

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach,
                DayOfWeek.FRIDAY,
                new TimeOfDay(13, 0))
        );

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(1, result.size());
        assertEquals(3, result.getFirst().getCount());
    }

    @Test
    void testGetCountByCoachesSorted() {
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");

        Group group = new Group("Акробатика", Age.CHILD, 60);

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach1,
                DayOfWeek.MONDAY,
                new TimeOfDay(10, 0))
        );

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach1,
                DayOfWeek.WEDNESDAY,
                new TimeOfDay(10, 0))
        );

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach1,
                DayOfWeek.FRIDAY,
                new TimeOfDay(10, 0))
        );

        timetable.addNewTrainingSession(new TrainingSession(
                group,
                coach2,
                DayOfWeek.TUESDAY,
                new TimeOfDay(18, 0))
        );

        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        assertEquals(2, result.size());

        assertEquals(coach1, result.get(0).getCoach());
        assertEquals(3, result.get(0).getCount());

        assertEquals(coach2, result.get(1).getCoach());
        assertEquals(1, result.get(1).getCount());
    }
}
