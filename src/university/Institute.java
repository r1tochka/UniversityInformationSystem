package university;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Кафедра факультета. */
public class Institute {
    private String name;
    private String address;
    private Set<ResearchAssociate> researchAssociates = new LinkedHashSet<>();

    public Institute(String name, String address) {
        setName(name);
        setAddress(address);
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public Set<ResearchAssociate> getResearchAssociates() {
        return Collections.unmodifiableSet(researchAssociates);
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Название кафедры не может быть пустым");
        this.name = name;
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) throw new IllegalArgumentException("Адрес кафедры не может быть пустым");
        this.address = address;
    }

    void addResearchAssociate(ResearchAssociate employee) { researchAssociates.add(employee); }
    void removeResearchAssociate(ResearchAssociate employee) { researchAssociates.remove(employee); }
}
