package module20.model;

import javax.persistence.*;
import java.util.List;

@Entity
public class SocialNetwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "socialNetwork")
    private List<Account> accounts;

    @ManyToMany(mappedBy = "socialNetworks")
    private List<Person> person;

    public SocialNetwork() {
    }

    public SocialNetwork(Long id, String name) {
        super();
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SocialNetwork{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
