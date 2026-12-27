package org.ndexbio.cx2.converter;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.ndexbio.cx2.aspect.element.core.FontFace;

public class FontFaceConverterTest {

	@Test
	public void test() {
	
					
		String testFontString = "Arial Italic";
		FontFace f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.ITALIC, f.getStyle());
		assertEquals (FontFace.NORMAL, f.getWeight());
		assertEquals (testFontString, f.getName());

		
		testFontString = "Dialog,plain,10";
		f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.NORMAL, f.getStyle());
		assertEquals (FontFace.NORMAL, f.getWeight());
		assertEquals ("Dialog", f.getName());

		testFontString = "Bookman Old Style Bold";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.NORMAL, f.getStyle());
		assertEquals (FontFace.BOLD, f.getWeight());
		
		testFontString = "AvenirNext-BoldItalic";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.ITALIC, f.getStyle());
		assertEquals (FontFace.BOLD, f.getWeight());

		testFontString = "Lucida Console";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_MONOSPACE_FONT, f.getFamily());
		assertEquals ( FontFace.NORMAL, f.getStyle());
		assertEquals (FontFace.NORMAL, f.getWeight());

		testFontString = "Perpetua";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.NORMAL, f.getStyle());
		assertEquals (FontFace.NORMAL, f.getWeight());

		testFontString = "Dialog.bold";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.NORMAL, f.getStyle());
		assertEquals (FontFace.BOLD, f.getWeight());

		testFontString = "Arial Bold Italic";
	    f = FontFaceConverter.convertFont(testFontString);
		
		assertEquals ( FontFace.PORTABLE_SANS_SERIF_FONT, f.getFamily());
		assertEquals ( FontFace.ITALIC, f.getStyle());
		assertEquals (FontFace.BOLD, f.getWeight());
		
	}

	@Test
	public void testFontsFromCytoscape() {
		// Cytoscape writes the name, the weight and the size
		checkFont("Arial-BoldMT,plain,12", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.NORMAL, FontFace.BOLD);
		checkFont("Arial-ItalicMT,plain,12", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.ITALIC, FontFace.NORMAL);
		checkFont("Arial-BoldItalicMT,plain,12", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.ITALIC, FontFace.BOLD);
		checkFont("ArialMT,plain,12", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("Helvetica-BoldOblique,plain,14", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.ITALIC, FontFace.BOLD);
		checkFont("SansSerif.plain,plain,10", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("SansSerif,bold,10", FontFace.PORTABLE_SANS_SERIF_FONT, FontFace.NORMAL, FontFace.BOLD);
	}

	@Test
	public void testSerifAndMonospaceFontsFromCytoscape() {
		checkFont("Georgia,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("Georgia-BoldItalic,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.ITALIC, FontFace.BOLD);
		checkFont("Serif.bold,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.BOLD);
		checkFont("TimesNewRomanPSMT,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("TimesNewRomanPS-BoldMT,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.BOLD);
		checkFont("Bodoni MT,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("Rockwell Extra Bold,plain,12", FontFace.PORTABLE_SERIF_FONT, FontFace.NORMAL, FontFace.BOLD);
		checkFont("Monospaced.plain,plain,12", FontFace.PORTABLE_MONOSPACE_FONT, FontFace.NORMAL, FontFace.NORMAL);
		checkFont("CourierNewPS-ItalicMT,plain,12", FontFace.PORTABLE_MONOSPACE_FONT, FontFace.ITALIC, FontFace.NORMAL);
	}

	private static void checkFont(String font, String family, String style, String weight) {
		FontFace f = FontFaceConverter.convertFont(font);
		assertEquals(family, f.getFamily(), font);
		assertEquals(style, f.getStyle(), font);
		assertEquals(weight, f.getWeight(), font);
		assertEquals(font.split(",")[0], f.getName());
	}
}
