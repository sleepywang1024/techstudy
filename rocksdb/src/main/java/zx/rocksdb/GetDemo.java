package zx.rocksdb;

import org.rocksdb.*;

public class GetDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		
		String k1 = new String(rocksDB.get("k1".getBytes()));
		
		
		System.out.println("k1:"+k1);

		System.out.println("exit!");

	}
}
