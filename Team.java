/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author msi
 */
import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Student2> members = new ArrayList<>();

    public void addMember(Student2 s) {
        members.add(s);
    }

    public List<Student2> getMembers() {
        return new ArrayList<>(members);
    }
}
