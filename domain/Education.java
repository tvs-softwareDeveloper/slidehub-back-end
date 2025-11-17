package domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "education")
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL)
    private Set<User> userList;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL)
    private List<Slide> slideList;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL)
    private Set<Screen> screenList;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL)
    private Set<BreakTime> breakTimeList;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Raspberry> raspberryList = new HashSet<>();

    //nieuw toegevoegtd
    @OneToMany(mappedBy = "parentEducation", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Playlist> playlists = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentEducation", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Vacation> vacationList;

    public Education() {}

    public Education(String name) {
        this.name = name;
    }


    public Set<User> RefreshUserList() {
        if (Objects.isNull(userList)) {
            userList = new HashSet<>();
        }
        return userList;
    }

    public Set<Screen> RefreshScreenList() {
        if (Objects.isNull(screenList)) {
            screenList = new HashSet<>();
        }
        return screenList;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Education education)) return false;
        return getId() == education.getId() && Objects.equals(getName(), education.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName());
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Slide> getSlideList() {
        return slideList;
    }

    public void setSlideList(List<Slide> slideList) {
        this.slideList = slideList;
    }

    @Override
    public String toString() {
        return "Education{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public Set<User> getUserList() {
        return userList;
    }

    public void setUserList(Set<User> userList) {
        this.userList = userList;
    }

    public Set<Raspberry> getRaspberryList() {
        return raspberryList;
    }

    public void setRaspberryList(Set<Raspberry> raspberryList) {
        this.raspberryList = raspberryList;
    }

    public Set<Screen> getScreenList() {
        return screenList;
    }

    public Set<Playlist> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(Set<Playlist> playlists) {
        this.playlists = playlists;
    }

    public void setScreenList(Set<Screen> screenList) {
        this.screenList = screenList;
    }

    public Set<BreakTime> getBreakTimeList() {
        return breakTimeList;
    }

    public void setBreakTimeList(Set<BreakTime> breakTimeList) {
        this.breakTimeList = breakTimeList;
    }

    public List<Vacation> getVacationList() {
        return vacationList;
    }

    public void setVacationList(List<Vacation> vacationList) {
        this.vacationList = vacationList;
    }
}
