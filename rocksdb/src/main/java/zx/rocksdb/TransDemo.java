package zx.rocksdb;

import org.rocksdb.*;

public class TransDemo {

	static{
		TransactionDB.loadLibrary();
	}
	
	static TransactionDB rocksDB; 
	static String path = "dbfile.rdb";
	
	public static void main(String[] args) throws Exception {
		Options options = new Options();  
		options.setCreateIfMissing(true);  
		rocksDB = TransactionDB.open(options,new TransactionDBOptions(), path); 
		Transaction txn = rocksDB.beginTransaction(new WriteOptions());
		txn.put("b1".getBytes(), "vt1".getBytes());
		txn.put("b1".getBytes(), "vt11111".getBytes());
		txn.put("b2".getBytes(), "vt1".getBytes());
		txn.delete("b2".getBytes());
		txn.commit();
		
		
		System.out.println("exit!");

	}
}
