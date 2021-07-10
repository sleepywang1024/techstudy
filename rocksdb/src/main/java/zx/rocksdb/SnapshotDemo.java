package zx.rocksdb;

import org.rocksdb.*;

public class SnapshotDemo {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		
		ReadOptions ro = new ReadOptions();
		ro.setSnapshot(rocksDB.getSnapshot());
		
		RocksIterator iter = rocksDB.newIterator(ro);
		for(iter.seekToFirst(); iter.isValid(); iter.next()) {  
			System.out.println("iter key:" + new String(iter.key()) + ", iter value:" + new String(iter.value()));  
		}
		
		rocksDB.releaseSnapshot(ro.snapshot());
		
		System.out.println("exit!");

	}
}
