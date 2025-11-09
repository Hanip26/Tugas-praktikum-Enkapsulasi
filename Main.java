/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan6;

/**
 *
 * @author msi
 */
public class Main {
    public static void main(String[] args) {
        // Student
        System.out.println("Nomer 1");
        Student s1 = new Student("Aldi", 85);
        System.out.println(s1.getName() + " : " + s1.getScore());
        s1.setScore(95);
        System.out.println("Setelah update: " + s1.getScore());

        // Student2
        System.out.println("\nNomer 2");
        Student2 s2 = new Student2("Rize", 90);
        Student2 s3 = new Student2("Kento", 70);
        System.out.println(s2.getName() + ":" + s2.getScore());
        System.out.println(s3.getName() + ":" + s3.getScore());
        s2.addScore(5);
        s3.addScore(10);
        System.out.println("Setelah ditambah:");
        System.out.println("- " + s2.getName() + " : " + s2.getScore());
        System.out.println("- " + s3.getName() + " : " + s3.getScore());
        s2.reduceScore(10);
        s3.reduceScore(5);
        System.out.println("Setelah dikurangi:");
        System.out.println("- " + s2.getName() + " : " + s2.getScore());
        System.out.println("- " + s3.getName() + " : " + s3.getScore());

        // Team
        System.out.println("\nNomer 3");
        Team team = new Team();
        team.addMember(s2);
        team.addMember(s3);
        System.out.println("Anggota tim:");
        for (Student2 st : team.getMembers()) {
            System.out.println("- " + st.getName() + " (" + st.getScore() + ")");
        }

        //ImmutableStudent
        System.out.println("\nNomer 4");
        ImmutableStudent im = new ImmutableStudent("Hanief", 70);
        ImmutableStudent im2 = im.withAddedScore(20);
        System.out.println(im.getName() + " : " + im.getScore());
        System.out.println("Setelah ditambah score (objek baru): " + im2.getScore());
    }
}
