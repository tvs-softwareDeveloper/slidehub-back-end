package domain;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.Objects;
@Entity
@Table(name = "raspberry")
public class Raspberry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "connection_code", nullable = false, unique = true)
    private String connectionCode;
    @Column(name = "port", nullable = false)
    private Integer port;
    @Column(name = "serial_id", nullable = false, unique = true)
    private String serialId;
    @Column(name = "ip", nullable = false)
    private String ip;
    @OneToOne
    @JoinColumn(name = "screen_id")
    @JsonManagedReference
    private Screen screen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "education_id", nullable = false)
    private Education parentEducation;
    public Raspberry(Integer id, String name, String connectionCode, Integer port, String serialId, Education parentEducation) {
        this.id = id;
        this.name = name;
        this.connectionCode = connectionCode;
        this.port = port;
        this.serialId = serialId;
        this.parentEducation = parentEducation;
        this.ip = ip;
    }
    public Raspberry() {
        this.name = "unregistered pi";
        this.port = 1;
        this.port = 22;
    }
    @Override
    public String toString() {
        return "Raspberry{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", connectionCode='" + connectionCode + '\'' +
                ", port=" + port +
                ", serialId='" + serialId + '\'' +
                ", parentEducation=" + parentEducation +
                ", ip='" + ip + '\'' +
                ", serialID='" + serialId + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Raspberry raspberry = (Raspberry) o;
        return Objects.equals(id, raspberry.id) &&
                Objects.equals(name, raspberry.name) &&
                Objects.equals(connectionCode, raspberry.connectionCode) &&
                Objects.equals(port, raspberry.port) &&
                Objects.equals(serialId, raspberry.serialId) &&
                Objects.equals(parentEducation, raspberry.parentEducation);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, name, connectionCode, port, serialId, parentEducation);
    }
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getConnectionCode() {
        return connectionCode;
    }
    public void setConnectionCode(String connectionCode) {this.connectionCode = connectionCode;}
    public Integer getPort() {return port;}
    public void setPort(Integer port) {this.port = port;}
    public Education getParentEducation() {
        return parentEducation;
    }
    public void setParentEducation(Education parentEducation) {
        this.parentEducation = parentEducation;
    }
    public String getSerialId() {
        return serialId;
    }
    public void setSerialId(String serialId) {
        this.serialId = serialId;
    }
    public Screen getScreen() {
        return screen;
    }
    public void setScreen(Screen screen) {
        this.screen = screen;
    }
    public String getIp() {
        return ip;
    }
    public void setIp(String ip) {
        this.ip = ip;
    }
}