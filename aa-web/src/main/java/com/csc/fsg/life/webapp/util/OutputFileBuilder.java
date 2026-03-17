package com.csc.fsg.life.webapp.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class OutputFileBuilder {
	
	private ZipOutputStream zos;
	private BufferedOutputStream bos;
	private StringBuffer data;
	private String columnDelim;
	private static final String rowDelim = "@";
	
	public void setData(StringBuffer data) {
		this.data = data;
	}

	public OutputFileBuilder(OutputStream os, boolean exportMultipleFiles, String columnDelim) {
		if (exportMultipleFiles)
			zos = new ZipOutputStream(os);
		else
			bos = new BufferedOutputStream(os);
		this.columnDelim = columnDelim;
	}
	
	public void buildRow(String... row) {
		if (data == null) {
			data = new StringBuffer();
		} else {
			data.append("\r\n");
			data.append(rowDelim);
		}
		boolean isFirstColumnValue = true;
		for (String cellValue : row) {
			if (columnDelim != null && columnDelim.trim().length() > 0) {
				if (isFirstColumnValue)
					isFirstColumnValue  = false;
				else
					data.append(columnDelim);
			}
			data.append(cellValue);
		}
	}
	
	public void writeInOutputStream(String fileNameWithFormat) throws IOException {
		if (data != null) {
			String rows[] = data.toString().split(rowDelim);
			if (zos != null)
				writeInZipStream(rows, fileNameWithFormat);
			else if (bos != null)
				write(rows);

			data = null;
		}
	}
	
	private void write(String rows[]) throws IOException {
		for (int i = 0; i < rows.length; i++)
			bos.write(rows[i].getBytes());
	}
	
	private void writeInZipStream(String rows[], String fileNameWithFormat) throws IOException {
		zos.putNextEntry(new ZipEntry(fileNameWithFormat));
		for (int i = 0; i < rows.length; i++)
			zos.write(rows[i].getBytes());
		
        zos.closeEntry();
	}
	
	public void closeStream() throws IOException {
		if (zos != null) {
			zos.flush();
			zos.close();
		}
		if (bos != null) {
			bos.flush();
			bos.close();
		}
	}
}
