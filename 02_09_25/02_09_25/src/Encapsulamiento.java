public class Encapsulamiento {
    public class Student{
        private String name;

    public String getName(){
        return name;  //getter
    }
    public void setName(String name){
        this.name = name.toLowerCase().replaceAll("\\s", "");  //setter
    }
    }
    public static void main(String[] args) {

    }
}
