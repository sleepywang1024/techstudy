package zx.rocksdb;

import org.rocksdb.Options;
import org.rocksdb.RocksDB;
import org.rocksdb.RocksIterator;
public class MergeDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 

		rocksDB.put("m1".getBytes(), "m1".getBytes());
		rocksDB.merge("m1".getBytes(), "m111111vvv".getBytes());
		
		System.out.println("exit!");

	}
}
