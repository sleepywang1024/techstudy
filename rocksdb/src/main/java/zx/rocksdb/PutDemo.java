package zx.rocksdb;

import org.rocksdb.Options;
import org.rocksdb.RocksDB;
import org.rocksdb.RocksIterator;
public class PutDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		rocksDB.put("a1".getBytes(), "a1111".getBytes());
		rocksDB.put("k1".getBytes(), "value11".getBytes());
		rocksDB.put("k2".getBytes(), "value22".getBytes());
		rocksDB.put("a2".getBytes(), "a2".getBytes());
		
		System.out.println("exit!");

	}
}
