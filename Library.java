abstract class Member implements Displayable{
    private int id;
    private String name; 
Member(int id,String name){
    this.id = id;
    this.name = name;
}
public int getId(){
    return id;
}
public String getName(){
    return name;
}
abstract double calculateFine(int lateDays);
public void display(){
    System.out.println("ID: " + getId() + ", Name: " + getName());
}
}
class StudentMember extends Member{
    StudentMember(int id,String name){
        super(id,name);
    }
@Override
public double calculateFine(int lateDays){
    double StudentFine = lateDays * 2;
    return StudentFine;
}


}
class StaffMember extends Member{
    StaffMember(int id,String name){
        super(id,name);
    }

@Override
public double calculateFine(int lateDays){
    double StaffFine = lateDays * 5;
    return StaffFine;
}

}
interface Displayable{
    public void display();
}
class Book implements Displayable{
    private String title;
    private String author;
Book(String title,String author){
    this.title = title;
    this.author = author;
}
    public void display(){
        System.out.println("title: " + title + "," + "author: " + author);
    }
}
class Library{
    public static void main(String[] args){
    Displayable[] details = new Displayable[3];
    details[0] = new StudentMember(1,"sugandhi");
    details[1] = new StaffMember(2,"Elangovan");
    details[2] = new Book("Java Basics", "Suriyakala");
for(int i=0;i<details.length;i++){
     details[i].display();
}
StudentMember obj = new StudentMember(1,"sugandhi");
System.out.println(obj.calculateFine(5));
}
}