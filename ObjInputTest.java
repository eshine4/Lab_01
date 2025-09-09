public class ObjInputTest {
    public static void main(String[] args) {
        SafeInputObj sio = new SafeInputObj();
        String name = sio.getNonZeroLenString("Enter your name");
        int yob = sio.getRangedInt("Enter year of birth", 1940, 2010);
        System.out.println("You entered: " + name + ", " + yob);
    }
}
