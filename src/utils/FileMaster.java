package utils;

import java.io.*;
import java.util.Scanner;

public class FileMaster {
	// creates files at project root directory
	private File file;
	private FileWriter writer;
	private Scanner reader;
	
	public FileMaster(String fileName) {
		this.file = new File(fileName);
		try {
			this.reader = new Scanner(this.file);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			this.writer = new FileWriter(this.file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void create() {
		try {
			System.out.println(file.getAbsolutePath());
			if (this.file.createNewFile()) {
				System.out.printf("File created at %s",this.file.getAbsolutePath());
			} else {
				System.out.println("File already exists!");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void write(String message) {
		try {
			this.writer.write(message + "\n");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String read() {
		if (this.reader.hasNext())
		{
			return this.reader.nextLine();
		}
		else {
			return "STOP";
		}
	}
	
	public void delete()
	{
		if (this.file.delete())
		{
			System.out.println("File deleted.");
		}
		else {
			System.out.println("Cannot delete file!");
		}
	}
	
	public void close()
	{
		try {
			this.writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.reader.close();
	}
	
}
