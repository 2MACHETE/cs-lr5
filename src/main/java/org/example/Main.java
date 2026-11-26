package org.example;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.File;
import java.util.ArrayList;

public class Main {

    @XmlRootElement(name = "students")
    @XmlAccessorType(XmlAccessType.FIELD)
    static class Students {
        @XmlElement(name = "student")
        ArrayList<Student> list = new ArrayList<>();
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    static class Student {
        String name;
        int age;
        Student() {}
        Student(String name, int age) { this.name = name; this.age = age; }
        public String dataToString() { return name + " (" + age + ")"; }
    }

    public static void main(String[] args) throws Exception {

        Students initial = new Students();
        initial.list.add(new Student("Вася", 21));
        initial.list.add(new Student("Петя", 22));
        initial.list.add(new Student("Кеша", 23));

        JAXBContext ctx = JAXBContext.newInstance(Students.class);

        Marshaller writer = ctx.createMarshaller();
        writer.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        writer.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");
        writer.marshal(initial, new File("students.xml"));

        Unmarshaller reader = ctx.createUnmarshaller();
        Students parsed = (Students) reader.unmarshal(new File("students.xml"));

        for (Student stud : parsed.list) System.out.println(stud.dataToString());
    }
}