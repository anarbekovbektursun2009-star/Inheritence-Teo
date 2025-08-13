package Task1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SubI subI=new SubI();
        subI.setName("Child1");
        subI.setAge(19);
        subI.education="Doctor";
        subI.hobby="Films";
        SubII subII=new SubII();
        subII.setName("Child 2");
        subII.setAge(18);
        subII.car="Cevrolet Camaro";
        subII.city="London";

        subI.getInfo();
        System.out.println(
                "Education: "+subI.education+"\n"+
                "Hobby: "+subI.hobby);

        subII.getInfo();
        System.out.println(
                "Car: "+subII.car+"\n"
                +"City: "+subII.city);
    }
}