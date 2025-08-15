package Tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.everyItem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.Before;
import org.junit.Test;

import com.core.java.assignment.Apparel;
import com.core.java.assignment.Nike;
import com.core.java.assignment.Puma;
import com.core.java.assignment.Utils.FileReaderUtils;

public class FileReaderTests {
	static File folder = null;
	static File[] files = null;
	
	@Before
    public void SetUpClass()
    {
		folder = new File("src/com/core/java/assignment/Files/");
		files = FileReaderUtils.getListOfFiles(folder);
    }
	
	@Test
	public void checkNumberOfFilesInDirectory() {
		int filesLength = files.length;
		
		assertEquals(4, filesLength);	
	}
	
	@Test
	public void checkDirectoryExists() {
		String folderLocation = "src\\com\\core\\java\\assignment\\Files";
		
		assertEquals(folderLocation, folder.getPath().toString());
	}
	
	@Test
	public void checkFilesAreOfCSVType() {
        List<String> fileNames = Arrays.stream(files)
                                       .map(File::getName)
                                       .collect(Collectors.toList());

        assertThat(fileNames, everyItem(containsString("csv")));
		
	}
	
	@Test
	public void checkDataIsReadFromFiles() {				
		List<File> threadFiles = Arrays.asList(files);
		
		List<String> data = null;
		
		for (File file: threadFiles) {
			try {
				data = Files.readAllLines(Paths.get(file.getPath()));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		assertTrue("Data should not be empty", data.size() > 0);
	}
	
	@Test
	public void checkDataIsAddedToDS() {
		List<File> threadFiles = Arrays.asList(files);
		
		Apparel<Puma> pumaWear = new Apparel<>();
		
		List<String> data = null;
		
		for (File file: threadFiles) {
			try {
				data = Files.readAllLines(Paths.get(file.getPath()));
				
				data.stream().forEach(content -> {
					String[] splitArr = content.split(",");
						
					if (content.startsWith("PUMA")) {
						pumaWear.addItems(new Puma(splitArr[0].trim(), splitArr[1].trim(),
								Integer.parseInt(splitArr[2].trim()), splitArr[3].trim()));
					}
				});
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		assertTrue("Puma data is not empty", pumaWear.getLength() > 0);
		
	}
	
	@Test
	public void checkAssignFilesToThreads() {
	    Map<String, List<File>> result = FileReaderUtils.assignFilesToThreads(files);
	    
	    List<File> thread1Files = result.get("thread1Files");
        List<File> thread2Files = result.get("thread2Files");
        
        assertNotNull(thread1Files);
        assertNotNull(thread2Files);
	}
}
