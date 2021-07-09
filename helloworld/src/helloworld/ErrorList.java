package helloworld;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class ErrorList {
	public static class Record {
//		public int recordNo;

		public String filePath = "";
		public int lineNo = 0;
		public int count = 0;

		public String getFileName() {
			File file = new File(filePath);
			return file.getName();
//			return filePath.substring(filePath.lastIndexOf('\\') + 1);
		};

		public String getFileShortName() {
			String name = getFileName();
			return name.length() > 16 ? name.substring(name.length() - 16) : name;
		};
	}

	public static void readin(ArrayList<Record> list) throws FileNotFoundException {

		Scanner sc = new Scanner(new FileReader("D:\\Devs\\sources\\helloworld\\in.txt"));

		while (sc.hasNextLine()) {
			String line = sc.nextLine();
			String[] group = line.split(" ");
			Record rcd = new Record();
			rcd.filePath = group[0];
			rcd.lineNo = Integer.parseInt(group[1]);
			rcd.count = 1;

			int index = 0;
			while (index < list.size()) {
				Record r = list.get(index);
				if (r.getFileName().equals(rcd.getFileName()) && r.lineNo == rcd.lineNo) {
					break;
				}

				index++;
			}

			if (index < list.size()) {
				Record rd;
				rd = list.get(index);
				rd.count += 1;
			} else {
				list.add(rcd);
			}

		}

		sc.close();
		return;
	}

	public static void sort(ArrayList<Record> list) {
		for (int i = 0; i < list.size(); i++) {
			Record iv = list.get(i);
			int ir = i;

			for (int j = i + 1; j < list.size(); j++) {
				if (iv.count < list.get(j).count)
					ir = j;
			}

			list.set(i, list.get(ir));
			list.set(ir, iv);
		}
	}

	public static void print(ArrayList<Record> list) {

		for (int i = 0; i < list.size() && i < 8; i++) {
			Record rcd = list.get(i);
			System.out.println(rcd.getFileShortName() + " " + rcd.lineNo + " " + rcd.count);
		}
	}

	public static void main(String[] args) throws Exception {
		ArrayList<Record> list = new ArrayList<Record>();
		readin(list);
		sort(list);
		print(list);
	}

}
