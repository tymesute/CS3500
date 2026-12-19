package cs3500.hw1.filesystem;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import javax.swing.text.AbstractDocument;

public class ExamplarFileSystem {

  /*@Test
  public void testPathInEmptyRootDirectory() {
    ExtDirectory root = new SimpleDirectory("root", List.of(), List.of());
    ReadOnlyFileSystem fileSystem =
            new ReadOnlyFileSystem(10 * Size.KILOBYTE.inBytes
                    , root);
    Assert.assertEquals("Checking capacity of filesystem",
            10 * Size.KILOBYTE.inBytes,
            fileSystem.capacity());
  }
*/

  private ExtDirectory SimpleDirectorySetupHelper() {
    ExtDirectory testDir = new SimpleDirectory("test-dir-name", List.of(), List.of());
    ContentFile testFile = new StringFile("test-file-name", "test-file-content");
    ExtDirectory testDir2 = new SimpleDirectory("test-dir-2", List.of(testDir), List.of(testFile));
    return testDir2; // Return the constructed directory for use in tests.
  }

  @Test(expected = IllegalArgumentException.class)
  public void StringFileConstructorNoName() {
    StringFile testFile = new StringFile("", "test-file-content");
  }


  @Test(expected = NullPointerException.class)
  public void StringFileConstructorNullContent() {
    StringFile testFile = new StringFile("test-file-name", null);
  }

  @Test
  public void StringFileEmptyContent() {
    StringFile testFile = new StringFile("test-file-name", "");
    Assert.assertEquals("Content should be empty", "", testFile.contents());
  }

  @Test(expected = NullPointerException.class)
  public void SimpleDirectoryWithNullContent() {
    ArrayList<ContentFile> files = new ArrayList<>();
    files.add(null);
    SimpleDirectory dir = new SimpleDirectory("dir", List.of(), files);
  }

  @Test(expected = NullPointerException.class)
  public void SimpleDirectoryConstructorNullDir() {
    ContentFile testFile = new StringFile("test-file-name", "test-file-content");
    SimpleDirectory testDir = new SimpleDirectory("test-dir-name", null, List.of(testFile));
  }

  @Test(expected = NullPointerException.class)
  public void SimpleDirectoryConstructorNullContent() {
    ExtDirectory testDir = new SimpleDirectory("root-dir-name", List.of(), List.of());
    SimpleDirectory testDir2 = new SimpleDirectory("test-dir-name", List.of(testDir), null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ReadOnlyDirectoryConstructorInsufficientCapacity() {
    ContentFile testFile = new StringFile("test-file-name", "test-file-content");
    ExtDirectory rootDir = new SimpleDirectory("root-dir-name", List.of(), List.of());
    ExtDirectory sd = new SimpleDirectory("sd", List.of(rootDir), List.of(testFile));

    ReadOnlyFileSystem fileSystem = new ReadOnlyFileSystem(Size.BYTE.inBytes, sd);

  }

  @Test(expected = NullPointerException.class)
  public void ReadOnlyDirectoryConstructorNullRoot() {
    ReadOnlyFileSystem fileSystem = new ReadOnlyFileSystem(Size.BYTE.inBytes, null);
  }

  @Test
  public void EmptySimpleDirectoryTotalSize() {
    ExtDirectory testDir = new SimpleDirectory("test-dir-name", List.of(), List.of());
    Assert.assertEquals("Should return total size of empty directory",
            4 * Size.KILOBYTE.inBytes, testDir.totalSize());
  }


  @Test
  public void SimpleDirectoryTotalSize() {
    ExtDirectory testDir2 = SimpleDirectorySetupHelper();
    Assert.assertEquals("Should return total size directory",
            (8 * Size.KILOBYTE.inBytes) + (17 * Size.BYTE.inBytes), testDir2.totalSize());
  }

  @Test
  public void SimpleDirectorySearchWithFile() {
    ExtDirectory testDir2 = SimpleDirectorySetupHelper();
    Assert.assertTrue(testDir2.search("test-dir-name"));
  }

  @Test
  public void SimpleDirectorySearchWithoutFile() {
    ExtDirectory testDir2 = SimpleDirectorySetupHelper();
    Assert.assertFalse(testDir2.search("test-dir-name-3"));
  }

  @Test
  public void SimpleDirectorySearchEmpty() {
    ExtDirectory testDir2 = SimpleDirectorySetupHelper();
    Assert.assertTrue(testDir2.search(""));
  }


  @Test(expected = IllegalArgumentException.class)
  public void SimpleDirectorySearchNull() {
    ExtDirectory testDir2 = SimpleDirectorySetupHelper();
    testDir2.search(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void ReadOnlyDirectorySearch() {
    ContentFile testFile = new StringFile("test-file-name", "test-file-content");
    ExtDirectory testDir = new SimpleDirectory("test-dir-name", List.of(), List.of(testFile));
    ReadOnlyFileSystem fileSystem = new ReadOnlyFileSystem(Size.KILOBYTE.inBytes, testDir);

    Assert.assertTrue(fileSystem.search("test-file-content"));
  }

  @Test
  public void PrettyPrintEmptyDirEmptyCont() {
    ExtDirectory root = new SimpleDirectory("root", List.of(), List.of());
    Assert.assertEquals(root.prettyPrint(), "+-root/");

  }

  @Test
  public void PrettyPrintWithContent() {
    ContentFile testFile = new StringFile("test-file-name", "test-file-content");
    ExtDirectory root = new SimpleDirectory("root", List.of(), List.of(testFile));
    Assert.assertEquals(root.prettyPrint(), "+-root/\n| +-test-file-name");
  }


  @Test
  public void PrettyPrintWithDir() {
    ExtDirectory dir = new SimpleDirectory("dir", List.of(), List.of());
    ExtDirectory root = new SimpleDirectory("root", List.of(dir), List.of());
    Assert.assertEquals(root.prettyPrint(), "+-root/\n| +-dir/");
  }

  @Test
  public void PrettyPrintEmptyDir() {
    StringFile fileA = new StringFile("fileA", "fileA-cont");
    StringFile fileB = new StringFile("fileB", "fileB-cont");
    SimpleDirectory emptyDir = new SimpleDirectory ("emptyDir", List.of(), List.of());
    SimpleDirectory dir = new SimpleDirectory("dir", List.of(emptyDir), List.of(fileA, fileB));
    ReadOnlyFileSystem totalDir = new ReadOnlyFileSystem(5 * Size.GIGABYTE. inBytes, dir);
    Assert. assertEquals(totalDir.prettyPrint(), "+-dir/\n| +-emptyDir/\n| +-fileA\n| +-fileB");
  }

  @Test
  public void ExDirectoryTestModifyingContent() {
    ExtDirectory dir = new SimpleDirectory("dir", List.of(), List.of());
    ExtDirectory dir1 = new SimpleDirectory("dir1", List.of(dir), List.of());
    ExtDirectory dir2 = new SimpleDirectory("dir2", List.of(dir1), List.of());
    List<ExtFile> originalContents = dir2.contents();
    originalContents.add(new StringFile("test-file-name", "test-file-content"));
    Assert.assertEquals(List.of(dir1), dir2.contents());
  }




}
