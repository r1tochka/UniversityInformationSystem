package university;

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Научный проект с датами начала и окончания. */
public class Project {
    private String name;
    private LocalDate start;
    private LocalDate end;
    private Set<Participation> participations = new LinkedHashSet<>();

    public Project(String name, LocalDate start, LocalDate end) {
        setName(name);
        setDates(start, end);
    }

    public String getName() { return name; }
    public LocalDate getStart() { return start; }
    public LocalDate getEnd() { return end; }
    public Set<Participation> getParticipations() {
        return Collections.unmodifiableSet(participations);
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название проекта не может быть пустым");
        this.name = name;
    }

    public void setDates(LocalDate start, LocalDate end) {
        if (start == null || end == null || end.isBefore(start)) {
            throw new IllegalArgumentException("Проверьте даты проекта");
        }
        this.start = start;
        this.end = end;
    }

    void addParticipation(Participation participation) { participations.add(participation); }

    public void removeParticipation(Participation participation) {
        if (participations.remove(participation)) {
            participation.getResearchAssociate().removeParticipation(participation);
        }
    }
}
