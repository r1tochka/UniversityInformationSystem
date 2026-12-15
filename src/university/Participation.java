package university;

/** Класс-ассоциация между научным сотрудником и проектом. */
public class Participation {
    private ResearchAssociate researchAssociate;
    private Project project;
    private int hours;

    public Participation(ResearchAssociate researchAssociate, Project project, int hours) {
        if (researchAssociate == null || project == null) throw new IllegalArgumentException("Сотрудник и проект обязательны");
        this.researchAssociate = researchAssociate;
        this.project = project;
        setHours(hours);
    }

    public ResearchAssociate getResearchAssociate() { return researchAssociate; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }

    public void setHours(int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Количество часов должно быть положительным");
        this.hours = hours;
    }
}
