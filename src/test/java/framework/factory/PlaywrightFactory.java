package framework.factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import framework.config.TestConfig;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class PlaywrightFactory {
    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    private PlaywrightFactory() {
    }

    public static Page initPage() {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(buildLaunchOptions());
        BrowserContext context = browser.newContext();
        Page page = context.newPage();

        PLAYWRIGHT.set(playwright);
        BROWSER.set(browser);
        CONTEXT.set(context);
        PAGE.set(page);

        return page;
    }

    private static BrowserType.LaunchOptions buildLaunchOptions() {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(TestConfig.isHeadless());

        String configuredExecutable = System.getProperty("browserExecutablePath", "").trim();
        if (!configuredExecutable.isEmpty()) {
            return options.setExecutablePath(Path.of(configuredExecutable));
        }

        Path detectedExecutable = detectSystemBrowserExecutable();
        if (detectedExecutable != null) {
            return options.setExecutablePath(detectedExecutable);
        }

        // Fall back to Chrome channel if an explicit executable path is not found.
        return options.setChannel("chrome");
    }

    private static Path detectSystemBrowserExecutable() {
        List<String> candidates = List.of(
                "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome",
                "/Applications/Microsoft Edge.app/Contents/MacOS/Microsoft Edge",
                "/Applications/Chromium.app/Contents/MacOS/Chromium",
                "/usr/bin/google-chrome",
                "/usr/bin/google-chrome-stable",
                "/usr/bin/chromium",
                "/usr/bin/chromium-browser"
        );

        for (String candidate : candidates) {
            Path candidatePath = Path.of(candidate);
            if (Files.isExecutable(candidatePath)) {
                return candidatePath;
            }
        }

        return null;
    }

    public static Page getPage() {
        return PAGE.get();
    }

    public static void closeBrowser() {
        if (PAGE.get() != null) {
            PAGE.get().close();
            PAGE.remove();
        }
        if (CONTEXT.get() != null) {
            CONTEXT.get().close();
            CONTEXT.remove();
        }
        if (BROWSER.get() != null) {
            BROWSER.get().close();
            BROWSER.remove();
        }
        if (PLAYWRIGHT.get() != null) {
            PLAYWRIGHT.get().close();
            PLAYWRIGHT.remove();
        }
    }
}

