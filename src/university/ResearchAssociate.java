package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Научный сотрудник, прикреплённый как минимум к одной кафедре. */
public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes = new ArrayList<>();
    private List<Participation> participations = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy,
                             List<Institute> institutes) {
        super(ssNo, name, email);
        setFieldOfStudy(fieldOfStudy);
        if (institutes == null || institutes.isEmpty()) {
            throw new IllegalArgumentException("Научный сотрудник должен быть прикреплён хотя бы к одной кафедре");
        }
        for (Institute institute : institutes) addInstitute(institute);
    }

    public String getFieldOfStudy() { return fieldOfStudy; }
    public List<Institute> getInstitutes() { return Collections.unmodifiableList(institutes); }
    public List<Participation> getParticipations() { return Collections.unmodifiableList(participations); }

    public void setFieldOfStudy(String fieldOfStudy) {
        if (fieldOfStudy == null || fieldOfStudy.isBlank()) throw new IllegalArgumentException("Область исследований не может быть пустой");
        this.fieldOfStudy = fieldOfStudy;
    }

    public void addInstitute(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Кафедра не задана");
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addResearchAssociate(this);
        }
    }

    /** Удаление запрещено, если сотрудник останется без кафедр. */
    public void removeInstitute(Institute institute) {
        if (institutes.size() == 1 && institutes.contains(institute)) {
            throw new IllegalStateException("У научного сотрудника должна остаться хотя бы одна кафедра");
        }
        if (institutes.remove(institute)) institute.removeResearchAssociate(this);
    }

    public Participation participateIn(Project project, int hours) {
        if (project == null) throw new IllegalArgumentException("Проект не задан");
        Participation participation = new Participation(this, project, hours);
        participations.add(participation);
        project.addParticipation(participation);
        return participation;
    }

    void removeParticipation(Participation participation) { participations.remove(participation); }

    @Override
    public String getEmployeeType() { return "Research associate"; }
}
