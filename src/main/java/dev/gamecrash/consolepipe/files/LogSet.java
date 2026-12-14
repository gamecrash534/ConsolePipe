package dev.gamecrash.consolepipe.files;

import dev.gamecrash.consolepipe.util.ArchiveUtil;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LogSet extends HashSet<Path> {
    private ArrayList<Path> logs;
    private int idx = 0;

    public LogSet(Set<Path> paths) {
        logs = new ArrayList<>(paths);
    }

    public Entry next() throws IOException {
        Path p = logs.get(idx++);
        try (InputStream is = Files.newInputStream(p, StandardOpenOption.READ)) {
            return new Entry(p.getFileName().toString(), ArchiveUtil.decompressGzip(is));
        }
    }

    public record Entry(String name, List<String> contents) {}
}
