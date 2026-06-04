package org.broadinstitute.barclay.argparser;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Tests for java.nio.file.Path support as an @Argument type.
 */
public class PathArgumentTest {

    @CommandLineProgramProperties(
            summary = "Test tool with Path arguments",
            oneLineSummary = "Test tool with Path arguments",
            programGroup = TestProgramGroup.class
    )
    class PathArguments {
        @Argument(doc = "An input path", optional = false)
        public Path INPUT;

        @Argument(doc = "An optional output path", optional = true)
        public Path OUTPUT;
    }

    @CommandLineProgramProperties(
            summary = "Test tool with Path collection argument",
            oneLineSummary = "Test tool with Path collection argument",
            programGroup = TestProgramGroup.class
    )
    class PathCollectionArguments {
        @Argument(doc = "A collection of input paths", optional = false)
        public List<Path> INPUTS = new ArrayList<>();
    }

    @Test
    public void testLocalPathArgument() {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", "/tmp/input.bam",
                "--OUTPUT", "/tmp/output.bam"
        }));
        Assert.assertEquals(args.INPUT, Path.of("/tmp/input.bam"));
        Assert.assertEquals(args.OUTPUT, Path.of("/tmp/output.bam"));
    }

    @Test
    public void testRelativePathArgument() {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", "relative/path/file.txt"
        }));
        Assert.assertEquals(args.INPUT, Path.of("relative/path/file.txt"));
    }

    @Test
    public void testPathArgumentWithSpaces() {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", "/path/with spaces/file.bam"
        }));
        Assert.assertEquals(args.INPUT, Path.of("/path/with spaces/file.bam"));
    }

    @DataProvider(name = "localPaths")
    public Object[][] localPaths() {
        return new Object[][]{
                {"/absolute/path/to/file.bam"},
                {"relative/path.vcf"},
                {"./current-dir-file.txt"},
                {"../parent-dir/file.txt"},
                {"simple_file.bam"},
        };
    }

    @Test(dataProvider = "localPaths")
    public void testVariousLocalPaths(final String pathString) {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", pathString
        }));
        Assert.assertEquals(args.INPUT, Path.of(pathString));
    }

    @Test
    public void testPathCollectionArgument() {
        final PathCollectionArguments args = new PathCollectionArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUTS", "/tmp/one.bam",
                "--INPUTS", "/tmp/two.bam",
                "--INPUTS", "/tmp/three.bam"
        }));
        Assert.assertEquals(args.INPUTS.size(), 3);
        Assert.assertEquals(args.INPUTS.get(0), Path.of("/tmp/one.bam"));
        Assert.assertEquals(args.INPUTS.get(1), Path.of("/tmp/two.bam"));
        Assert.assertEquals(args.INPUTS.get(2), Path.of("/tmp/three.bam"));
    }

    @Test
    public void testFileURIPath() {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", "file:///tmp/input.bam"
        }));
        Assert.assertEquals(args.INPUT, Path.of("/tmp/input.bam"));
    }

    @Test
    public void testOptionalPathArgumentNull() {
        final PathArguments args = new PathArguments();
        final CommandLineArgumentParser parser = new CommandLineArgumentParser(args);
        Assert.assertTrue(parser.parseArguments(System.err, new String[]{
                "--INPUT", "/tmp/input.bam"
        }));
        Assert.assertEquals(args.INPUT, Path.of("/tmp/input.bam"));
        Assert.assertNull(args.OUTPUT);
    }
}
