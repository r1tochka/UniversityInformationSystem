package university;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Факультет; факультет содержит кафедры и имеет не более одного декана. */
public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

    public Faculty(String name) { setName(name); }

    public String getName() { return name; }
    public Employee getDean() { return dean; }
    public List<Institute> getInstitutes() { return Collections.unmodifiableList(institutes); }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название факультета не может быть пустым");
        this.name = name;
    }

    public void setDean(Employee dean) { this.dean = dean; }

    /** Добавляет кафедру в состав факультета (композиция). */
    public void addInstitute(Institute institute) {
        if (institute == null) throw new IllegalArgumentException("Кафедра не задана");
        if (!institutes.contains(institute)) institutes.add(institute);
    }

    public void removeInstitute(Institute institute) { institutes.remove(institute); }
}
