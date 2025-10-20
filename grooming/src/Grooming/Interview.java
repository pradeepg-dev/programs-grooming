package Grooming;

public class Interview {
	public static void main(String[] args) {
		String str = "public static void main";
		str = str + " ";
		char[] ar = str.toCharArray();
		String temp = "";
		for (int i = 0; i < ar.length; i++) {
			if (ar[i] != ' ') {
				temp = temp + ar[i];

			} else {
				char[] arr = temp.toCharArray();
				int count = 0;
				for (int j = 0; j < arr.length; j++) {
					if (arr[j] != 'A' && arr[j] != 'E' && arr[j] != 'I' && arr[j] != 'O' && arr[j] != 'U'
							&& arr[j] != 'a' && arr[j] != 'e' && arr[j] != 'i' && arr[j] != 'o' && arr[j] != 'u') {
						count++;
					}
				}
				if (count >= 3) {
					for (int j = 0; j < arr.length; j++) {
						if (arr[j] == 'A' || arr[j] == 'E' || arr[j] == 'I' || arr[j] == 'O' || arr[j] == 'U'
								|| arr[j] == 'a' || arr[j] == 'e' || arr[j] == 'i' || arr[j] == 'o' || arr[j] == 'u') {
							arr[j] = ' ';
						}
					}

				}
				System.out.print(new String(arr) + " ");
				temp = "";

			}
		}
	}
}
