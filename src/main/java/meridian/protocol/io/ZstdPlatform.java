package meridian.protocol.io;

import javax.annotation.Nullable;
import java.util.Locale;

public final class ZstdPlatform {

    private ZstdPlatform() {
    }

    /**
     * Whether the bundled libzstd native library exists for the running OS and architecture.
     */
    public static boolean isSupported() {
        var path = nativeResourcePath();
        return path != null && ZstdPlatform.class.getResource(path) != null;
    }

    @Nullable
    static String nativeResourcePath() {
        return nativeResourcePath(System.getProperty("os.name"), System.getProperty("os.arch"));
    }

    @Nullable
    static String nativeResourcePath(String osName, String arch) {
        var rid = runtimeIdentifier(osName, arch);
        if (rid == null) return null;
        var file = rid.startsWith("linux") ? "libzstd.so" : rid.startsWith("osx") ? "libzstd.dylib" : "zstd.dll";
        return "/native/" + rid + "/" + file;
    }

    /**
     * The runtime identifier, such as {@code linux-arm64}, of the directory that holds the bundled native libraries
     * for the given OS and architecture. Returns {@code null} if no native libraries are bundled for that platform.
     */
    @Nullable
    public static String runtimeIdentifier(String osName, String arch) {
        var os = osName.toLowerCase(Locale.ROOT);
        var cpu = switch (arch.toLowerCase(Locale.ROOT)) {
            case "amd64", "x86_64" -> "x64";
            case "aarch64" -> "arm64";
            default -> null;
        };
        if (cpu == null) return null;
        if (os.contains("linux")) return "linux-" + cpu;
        if (os.contains("mac") || os.contains("darwin")) return "arm64".equals(cpu) ? "osx-arm64" : null;
        if (os.contains("win")) return "win-" + cpu;
        return null;
    }
}
