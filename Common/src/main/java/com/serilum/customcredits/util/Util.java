package com.serilum.customcredits.util;

import com.natamus.collective.functions.DataFunctions;
import com.serilum.customcredits.data.Constants;
import com.serilum.customcredits.data.Variables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class Util {
	private static final String dirpath = DataFunctions.getConfigDirectory() + File.separator + Reference.MOD_ID;
	private static final File dir = new File(dirpath);

	public static final String creditsFilePath = dirpath + File.separator + "credits.json";
	public static final File creditsFile = new File(creditsFilePath);

	public static final String poemFilePath = dirpath + File.separator + "poem.txt";
	public static final File poemFile = new File(poemFilePath);

	public static final String postCreditsFilePath = dirpath + File.separator + "postcredits.txt";
	public static final File postCreditsFile = new File(postCreditsFilePath);

	public static void showCredits(boolean showPoem, boolean showCredits, boolean showPostCredits) {
		Constants.mc.tell(() -> {
			Variables.showPoem = showPoem;
			Variables.showCredits = showCredits;
			Variables.showPostCredits = showPostCredits;

			boolean showEndScreen = showPoem || showPostCredits;
			Constants.mc.setScreen(new WinScreen(showEndScreen, () -> {
				Constants.mc.setScreen(null);
			}));
		});
	}

	public static boolean showCreditsFromActionBar(Component actionBarText) {
		if (!(actionBarText.getContents() instanceof TranslatableContents translatableContents)) {
			return false;
		}

		switch (translatableContents.getKey()) {
			case "customcredits.show.all" -> showCredits(true, true, true);
			case "customcredits.show.poem" -> showCredits(true, false, false);
			case "customcredits.show.credits" -> showCredits(false, true, false);
			case "customcredits.show.postcredits" -> showCredits(false, false, true);
			default -> {
				return false;
			}
		}

		return true;
	}

	public static void createDefaultFiles() throws IOException {
		Minecraft mc = Minecraft.getInstance();

		if (!dir.isDirectory() || !creditsFile.isFile() || !poemFile.isFile() || !postCreditsFile.isFile()) {
			dir.mkdirs();

			if (!creditsFile.isFile()) {
				Reader creditsReader = mc.getResourceManager().openAsReader(ResourceLocation.fromNamespaceAndPath("minecraft", "texts/credits.json"));
				byte[] bytes = IOUtils.toByteArray(creditsReader, StandardCharsets.UTF_8);

				File file = new File(creditsFilePath);
				FileUtils.writeByteArrayToFile(file, bytes);

				creditsReader.close();
			}

			if (!poemFile.isFile()) {
				Reader poemReader = mc.getResourceManager().openAsReader(ResourceLocation.fromNamespaceAndPath("minecraft", "texts/end.txt"));
				byte[] bytes = IOUtils.toByteArray(poemReader, StandardCharsets.UTF_8);

				File file = new File(poemFilePath);
				FileUtils.writeByteArrayToFile(file, bytes);

				poemReader.close();
			}

			if (!postCreditsFile.isFile()) {
				Reader postCreditsReader = mc.getResourceManager().openAsReader(ResourceLocation.fromNamespaceAndPath("minecraft", "texts/postcredits.txt"));
				byte[] bytes = IOUtils.toByteArray(postCreditsReader, StandardCharsets.UTF_8);

				File file = new File(postCreditsFilePath);
				FileUtils.writeByteArrayToFile(file, bytes);

				postCreditsReader.close();
			}
		}
	}

	public static String getFileText(File file) {
		try {
			return Files.readString(file.toPath(), StandardCharsets.UTF_8);
		}
		catch (IOException ignored) {
			return "";
		}
	}

	public static void setFileText(File file, String text) {
		try {
			PrintWriter writer = new PrintWriter(file, StandardCharsets.UTF_8);
			writer.print(text);
			writer.close();
		}
		catch (IOException ignored) { }
	}
}
