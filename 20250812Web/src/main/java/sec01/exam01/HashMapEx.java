package sec01.exam01;

import java.util.HashMap;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {
		
		Map<String, Integer> map = new HashMap<String, Integer>();
		
		map.put("신용권", 85);
		map.put("홍길동", 90);
		map.put("동장군", 80);
		map.put("홍길동", 95);
		System.out.println("총 Entry 수: " + map.size());
		
		System.out.println("\t홍길동 : " + map.get("홍길동"));
		System.out.println();
		
		System.out.println("*********");
		for (String name : map.keySet()) {
			System.out.println(map.get(name));
		}
		System.out.println("*********");
		
		Set<String> keySet = map.keySet()
	}

}
