import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import java.util.Enumeration;
import java.util.Hashtable;

public class Membership {
    static boolean addAllInfo;
    static File outputFile;
    static Person newPerson = new Person();

    public static void main(String[] args) {
        String ins, flag;
        File inputFile;
        Hashtable<Long, Person> hashtable = new Hashtable<>();

        // Check if the correct number of command-line arguments are provided
        if (args.length != 7) {
            System.out.println("Wrong Number of Flags");
            return;
        }

        // Iterate through the command-line arguments
        for (String arg : args) {
            if (!arg.startsWith("-")) {
                continue;
            }

            // Parse flag and argument from the command-line argument
            int equalsSign = arg.indexOf("=");
            if (equalsSign == -1) {
                // Print error message if the flag is incorrectly formatted
                System.err.println("Error in flag " + arg);
                continue;
            }
            
            // Extract flag and argument
            ins = arg;
            flag = ins.substring(1, equalsSign);

            // Process each flag
            switch (flag) {
                case "firstname" -> newPerson.firstname = ins.substring(equalsSign + 1);
                case "lastname" -> newPerson.lastname = ins.substring(equalsSign + 1);
                case "phone" -> newPerson.phoneNum = Long.parseLong(ins.substring(equalsSign + 1));
                case "NewYork" -> newPerson.NewYork = Boolean.parseBoolean(ins.substring(equalsSign + 1));
                case "outputFile" -> {
                    // Set output file and create it if it doesn't exist
                    outputFile = new File(ins.substring(equalsSign + 1));
                    if (!outputFile.exists()) {
                        try {
                            outputFile.createNewFile();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }

                case "inputFile" -> {
                        // Read data from input file and fill up the hashtable
						String data = "";
						inputFile = new File(ins.substring(equalsSign+1)+".txt");
						//When the input file is provided, it will read the information within it and provide it to the hashtable
						Scanner myReader;
						try {
							myReader = new Scanner(inputFile);
							while(myReader.hasNextLine()) {
								Person fileperson = new Person();
								 data = myReader.nextLine();
								 int index = data.indexOf(" ");
								 String info = data.substring(0, index);
								 fileperson.firstname = info;
									
								 data = data.substring(index+3);
								 index = data.indexOf(" ");
								 info = data.substring(0, index);
								 fileperson.lastname = info;
									
								 data = data.substring(index+3);
								 index = data.indexOf(" ");
								 info = data.substring(0, index);
								 fileperson.phoneNum = Long.parseLong(info);
								 
								 fileperson.NewYork = Boolean.parseBoolean(data.substring(index+3));
								 
                            // Check that every person has a unique phone number to use as their ID
                            if(hashtable.containsKey(fileperson.phoneNum)) {
									 System.out.println("Phone Number already in use!" + " Name: " + hashtable.get(fileperson.phoneNum).firstname + " " + hashtable.get(fileperson.phoneNum).lastname + " Phone#: " + hashtable.get(fileperson.phoneNum).phoneNum + " Living in New York? " + hashtable.get(fileperson.phoneNum).NewYork);
								 }else {
									 hashtable.put(fileperson.phoneNum, fileperson); 
								 }
							}
							myReader.close();
						} catch (FileNotFoundException e) {
							e.printStackTrace();
						}

                }
                
                
                case "addAllInfo" -> addAllInfo = Boolean.parseBoolean(ins.substring(equalsSign + 1));
                default -> System.err.println("ParseCmdLine: Illegal Option " + flag);
            }
        }

        // Enumerate hashtable to write to output file
        Enumeration<Long> keys = hashtable.keys();
        try {
            FileWriter myWriter = new FileWriter(outputFile + ".txt");
            if (addAllInfo) {
                // Write all information to output file if addAllInfo is true
                while (keys.hasMoreElements()) {
                    Long key = keys.nextElement();
                    myWriter.write(hashtable.get(key).firstname + " | " + hashtable.get(key).lastname + " | " + hashtable.get(key).phoneNum + " | " + hashtable.get(key).NewYork + "\n");
                }
            }
            
            // Write new person's information to output file or display error if phone number already exists
            if (!hashtable.containsKey(newPerson.phoneNum)) {
                myWriter.write(newPerson.firstname + " | " + newPerson.lastname + " | " + newPerson.phoneNum + " | " + newPerson.NewYork);
            } else {
                myWriter.write("Phone Number already in use!" + " Name: " + newPerson.firstname + " " + newPerson.lastname + " Phone#: " + newPerson.phoneNum + " Living in New York? " + newPerson.NewYork);
            }
            myWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
