package university;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Учебный курс. */
public class Course {
    private final int id;
    private String name;
    private float weeklyDuration;
    private Set<Lecturer> lecturers = new LinkedHashSet<>();

    public Course(int id, String name, float weeklyDuration) {
        if (id <= 0) throw new IllegalArgumentException("ID курса должен быть положительным");
        this.id = id;
        setName(name);
        setWeeklyDuration(weeklyDuration);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public float getWeeklyDuration() { return weeklyDuration; }
    public Set<Lecturer> getLecturers() { return Collections.unmodifiableSet(lecturers); }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название курса не может быть пустым");
        this.name = name;
    }

    public void setWeeklyDuration(float weeklyDuration) {
        if (weeklyDuration <= 0) throw new IllegalArgumentException("Количество часов в неделю должно быть положительным");
        this.weeklyDuration = weeklyDuration;
    }

    void assignLecturer(Lecturer lecturer) { lecturers.add(lecturer); }
    void removeLecturer(Lecturer lecturer) { lecturers.remove(lecturer); }
}
