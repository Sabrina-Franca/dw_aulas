package br.unesp.cine.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "users")
@Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="User_Type")
public class User implements UserDetails{
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    private String email;
    private String password;
    private UserRole role;

    @OneToMany(mappedBy="user", cascade=CascadeType.ALL, fetch=FetchType.EAGER)
    private List<Cellphone> cellphones = new ArrayList<Cellphone>();

    @JsonIgnore
    @ManyToMany(fetch=FetchType.EAGER)
    @JoinTable(name="cameras_usuarios",
                uniqueConstraints=@UniqueConstraint(
                    columnNames={"camera_id", "user_id"}, 
                    name="unique_user_camera"
                ),
                joinColumns=@JoinColumn(
                    name="user_id", 
                    referencedColumnName="id", 
                    table="users", 
                    unique=false
                ),
                inverseJoinColumns=@JoinColumn(
                    name="camera_id", 
                    referencedColumnName="id", 
                    table="camera", 
                    unique=false
                )
    )
    private List<Camera> cameras;

    public User() {
    }

    public User(String login, String password, UserRole role){
        this.email = login;
        this.password = password;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getpassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Cellphone> getCellphones() {
        return cellphones;
    }

    public void setCellphones(List<Cellphone> cellphones) {
        this.cellphones = cellphones;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }   

    @Override
    public String getPassword(){
        return this.getpassword();
    }

    @Override
    public String getUsername() {
        return this.getEmail();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.role == UserRole.ADMIN) {
            return List.of(
                new SimpleGrantedAuthority("ROLE_ADMIN"),
                new SimpleGrantedAuthority("ROLE_USER")
            );
        }else{
            return List.of(new SimpleGrantedAuthority("ROLE_USER"));
        }
    }

    public List<Camera> getCameras() {
        return cameras;
    }

    public void setCameras(List<Camera> cameras) {
        this.cameras = cameras;
    }

}
