package zx.rocksdb;

import java.util.*;
import org.rocksdb.*;

public class MGetDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		
		ArrayList<byte[]> lst =new ArrayList<byte[]>();
		lst.add("k1".getBytes());
		lst.add("k2".getBytes());
		
		List<byte[]> lst2 = rocksDB.multiGetAsList(lst);
		
		String k1 = new String(lst2.get(0));
		String k2 = new String(lst2.get(1));
		
		System.out.println("k1:"+k1);
		System.out.println("k2:"+k2);

		System.out.println("exit!");

	}
}
