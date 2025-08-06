package com.crm.generic.fileutiltiy;

import java.io.FileInputStream;
import java.util.Properties;

import com.crm.generic.ipathcontant.IpathConstant;

public class FileUtility {
	
	/**
	 * @author Ashwani Verma
	 * This method is used to fetch the data from properties file.
	 * @param key
	 * @return
	 * @throws Throwable
	 */
	public String getDataFromPropertiesFile(String key) throws Throwable {
		FileInputStream fis=new FileInputStream(IpathConstant.propPath);
		Properties prop=new Properties();
		prop.load(fis);
		return prop.getProperty(key);
	}
	
	

}
