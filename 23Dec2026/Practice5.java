
public class Practice5 {
    public static void main(String[] args) {

        int code = Integer.parseInt(args[0]);

        if ((code & 1) == 1) {
            System.out.print("View: Yes | ");
        } else {
            System.out.print("View: No | ");
        }

        if ((code & 2) == 2) {
            System.out.print("Edit: Yes | ");
        } else {
            System.out.print("Edit: No | ");
        }

        if ((code & 4) == 4) {
            System.out.print("Delete: Yes");
        } else {
            System.out.print("Delete: No");
        }
    }
}
