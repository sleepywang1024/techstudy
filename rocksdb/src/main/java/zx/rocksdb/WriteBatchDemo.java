package zx.rocksdb;

import org.rocksdb.*;

public class WriteBatchDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		WriteBatch writeBatch = new WriteBatch();
		writeBatch.put("b1".getBytes(), "v1".getBytes());
		writeBatch.put("b1".getBytes(), "v11".getBytes());
		writeBatch.put("b2".getBytes(), "v1".getBytes());
		writeBatch.delete("b2".getBytes());
		writeBatch.put("b3".getBytes(), "v3".getBytes());
		
		WriteOptions wo = new WriteOptions();
		wo.setSync(true);
		rocksDB.write(new WriteOptions(), writeBatch);

		
		System.out.println("exit!");

	}
}
