package algorithm;

import java.util.Scanner;

public class BaekJoon_2309 {
	public static void main(String[] args) {
//		스캐너로 수 9개 받고
//		for문 돌려서 일곱 난쟁이의 키의 합 == 100
// 		일곱 난쟁이의 키를 오름차순으로 출력한다
//		버블정렬
		Scanner sc = new Scanner(System.in);
		int[] nanjeng = new int[9];
		int i = 0, sum = 0, result = 0;
		while(i < nanjeng.length) {
			nanjeng[i] = sc.nextInt();
			sum += nanjeng[i];
			
			int j = 0;
			while(j < nanjeng.length - 2) {
				if(sum - nanjeng[i] - nanjeng[j] == 100) {
					if(nanjeng[j] > nanjeng[j+1]) {
						int temp = nanjeng[j];
						nanjeng[j] = nanjeng[j+1];
						nanjeng[j+1] = temp;
					}
				}
				j++;
			}
			i++;
			System.out.println(nanjeng[j]);
		}
	}
}
