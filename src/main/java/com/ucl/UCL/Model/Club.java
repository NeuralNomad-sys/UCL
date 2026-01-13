package com.ucl.UCL.Model;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name="club")
public class Club {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID club_id;
    private String  club_name;
    private String  club_logo_url;
    private String  club_location;
    private String  about;
    private UUID club_admin_id;

    public Club(){

    }
    public Club(UUID id,String name, String logo, String location, String about, UUID admin_id){
        this.club_id = id;
        this.club_name = name;
        this.club_logo_url = logo;
        this.club_location = location;
        this.about = about;
        this.club_admin_id = admin_id;
    }

    public UUID getClub_id(){return club_id;}

    public String getClub_name() {
        return club_name;
    }

    public String getClub_location() {
        return club_location;
    }

    public String getClub_logo_url() {
        return club_logo_url;
    }

    public String getAbout() {
        return about;
    }

    public UUID getClub_admin_id() {
        return club_admin_id;
    }

    public void setClub_id(UUID club_id) {
        this.club_id = club_id;
    }

    public void setClub_name(String club_name) {
        this.club_name = club_name;
    }

    public void setClub_logo_url(String club_logo_url) {
        this.club_logo_url = club_logo_url;
    }

    public void setClub_location(String club_location) {
        this.club_location = club_location;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public void setClub_admin_id(UUID club_admin_id) {
        this.club_admin_id = club_admin_id;
    }
}
