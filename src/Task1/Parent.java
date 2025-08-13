package Task1;

public class Parent {
    private String name;
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void getInfo(){
        System.out.println("\n"+
                "Name: "+name+"\n"+
                "Age: "+age);
    }
}
