package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Научный сотрудник, который также ведёт учебные курсы. */
public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy,
                    List<Institute> institutes) {
        super(ssNo, name, email, fieldOfStudy, institutes);
    }

    public List<Course> getCourses() { return Collections.unmodifiableList(courses); }

    public void teach(Course course) {
        if (course == null) throw new IllegalArgumentException("Курс не задан");
        if (!courses.contains(course)) {
            courses.add(course);
            course.assignLecturer(this);
        }
    }

    public void stopTeaching(Course course) {
        if (courses.remove(course)) course.removeLecturer(this);
    }
}
