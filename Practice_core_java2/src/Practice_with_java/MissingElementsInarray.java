package Practice_with_java;

public class MissingElementsInarray {
	
	public static void main(String[] args)
	{
		int arr[] = {1, 2, 4, 6, 8};

        System.out.println("Missing elements are:");

        for (int i = 1; i <= 8; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {

                if (i == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                System.out.println(i);
            }
        }
	}

}
