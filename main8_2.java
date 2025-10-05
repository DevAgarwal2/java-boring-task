public class main8_2 {
    public static void main(String[] args) {
        try {
            int arr[] = new int[3];
            arr[5] = 10; // ArrayIndexOutOfBoundsException
            int num = Integer.parseInt("abc"); // NumberFormatException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e);
        } catch (NumberFormatException e) {
            System.out.println("Number format error: " + e);
        } catch (Exception e) {
            System.out.println("General exception: " + e);
        }
    }
}
