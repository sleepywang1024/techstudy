package zx.rocksdb;

import org.rocksdb.Options;
import org.rocksdb.ReadOptions;
import org.rocksdb.RocksDB;
import org.rocksdb.RocksIterator;
public class RangeScan {

	static{
		RocksDB.loadLibrary();
	}
	
	static RocksDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = RocksDB.open(options, path); 
		String prefix = "k";

		RocksIterator iter = rocksDB.newIterator();
		for (iter.seek(prefix.getBytes()); iter.isValid(); iter.next()) {
			String key = new String(iter.key());
			if (!key.startsWith(prefix))
				break;

			System.out.println("iter key:" + new String(iter.key()) + ", iter value:" + new String(iter.value()));

		}

		System.out.println("exit!");


	}
}
