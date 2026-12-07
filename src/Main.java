//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@FunctionalInterface
interface A{
    void show();
}
/* B implements A{
    public void show(){
        System.out.println("in Show");
    }
}*/

public class Main {
    public static void main(String[] args) {
          A obj = new A(){
              public void show() {
                  System.out.println("in Show");
              }
          };
          obj.show();
    }
}