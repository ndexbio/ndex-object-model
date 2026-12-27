package org.ndexbio.cx2.converter;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.ndexbio.cx2.aspect.element.core.FontFace;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
/**
 * Conversion from common OS font faces to the most basic web-safe fonts.
 * 
 * Common font names are collected from https://www.cssfontstack.com/
 * 
 * Java Logical font names are also included: https://docs.oracle.com/javase/tutorial/2d/text/fonts.html#logical-fonts
 * 
 * @author dotasek.dev@gmail.com
 *
 */
public class FontFaceConverter {
	
	static final Set<String> SERIF_FONTS = Set.of("bigcaslon", "bodonimt", "bookantiqua", "calistomt",

			"cambria", "didot", "garamond", "georgia",

			"goudyoldstyle", "hoeflertext", "lucidabright", "palatino",

			"perpetua", "rockwell", "rockwellextrabold", "baskerville",

			"timesnewroman", "timesnewromanps",
			
			"serif" // Java Logical Font
			);

	static final Set<String> SANS_SERIF_FONTS = Set.of("arial", "arialblack", "arialmt", "arialnarrow",
			"arialroundedmtbold",

			"avantgarde", "calibri", "candara", "centurygothic",

			"franklingothicmedium", "futura", "geneva", "gillsans",

			"helveticaneue", "impact", "lucidagrande", "optima",

			"segoeui", "tahoma", "trebuchetms", "verdana",
			
			"dialog", "sansserif" // Java Logical Font
			);

	static final Set<String> MONO_FONTS = Set.of("consolas", "couriernew", "couriernewps", "lucidaconsole", "lucidasanstypewriter",
			"monaco", "andalemono", 
			"dialoginput", "monospace", "monospaced" // Java Logical Font
			);
	
	/* The family, weight and style in a normalized font name. PostScript names can have an MT at the end, e.g. Arial-BoldItalicMT. */
	private static final Pattern FONT_NAME_PATTERN = Pattern.compile("^(.*?)(bold)?(italic|oblique)?(plain|regular)?(mt)?$");
	
	static final String PORTABLE_SERIF_FONT = "serif";
	static final String PORTABLE_SANS_SERIF_FONT = "sans-serif";
	static final String PORTABLE_MONOSPACE_FONT = "monospace";
	static final String ALPHANUMERIC_REGEX = "[^a-zA-Z0-9]";

	
	/**
	 * Convert a font in a CX1 visual property to a CX2 font face.
	 * 
	 * @param fontString a font as Cytoscape writes it: name, weight (bold or plain) and size separated by commas,
	 *                   e.g. "Arial-BoldMT,plain,12". The weight and size are optional.
	 * @return the font face
	 */
	public static FontFace convertFont(String fontString) {
		final String[] fields = fontString.split(",");
		final String normalizedFont = fields[0].replaceAll(ALPHANUMERIC_REGEX, "").toLowerCase();
	
		final Matcher matcher = FONT_NAME_PATTERN.matcher(normalizedFont);
		matcher.matches();   // always true, because all the parts are optional
		
		final boolean isBold = matcher.group(2) != null 
				|| (fields.length > 1 && fields[1].trim().equalsIgnoreCase(FontFace.BOLD));
		final String fontWeight = isBold ? FontFace.BOLD : FontFace.NORMAL;
		final String fontStyle = matcher.group(3) != null ? FontFace.ITALIC : FontFace.NORMAL;
		
		// Some of the names in the lists end with MT or Bold themselves
		final String fontName = isKnownFont(normalizedFont) ? normalizedFont : matcher.group(1);
		
		final String fontFamily;
		if (SANS_SERIF_FONTS.contains(fontName)) {
			fontFamily = PORTABLE_SANS_SERIF_FONT;
		}
		else if (SERIF_FONTS.contains(fontName)) {
			fontFamily = PORTABLE_SERIF_FONT;
		}
		else if (MONO_FONTS.contains(fontName)) {
			fontFamily = PORTABLE_MONOSPACE_FONT;
		} else {
			fontFamily = PORTABLE_SANS_SERIF_FONT;
		}
		FontFace result = new FontFace(fontFamily, fontStyle, fontWeight);
		result.setName(fields[0]);
		return result;
	}
	
	
	private static boolean isKnownFont(String fontName) {
		return SANS_SERIF_FONTS.contains(fontName) || SERIF_FONTS.contains(fontName) || MONO_FONTS.contains(fontName);
	}

	public static String convertToCX1String(FontFace font) {
		if ( font.getName()!=null && font.getName().length()>0)
			return font.getName();
		
		String result = font.getFamily();
		if (font.getWeight().equals(FontFace.BOLD)) {
			if ( font.getStyle().equals(FontFace.ITALIC)) {
				result += " Bold Italic";
			} else
				result += " Bold";
		} else if ( font.getStyle().equals(FontFace.ITALIC)) {
			result += " Italic";
		}
		return result;
	}

	public static void main(String[] args) throws JsonProcessingException {
		String[] testFontStrings = new String[] {
			"Arial Italic",
			"Bookman Old Style Bold",
			"AvenirNext-BoldItalic",
			"Lucida Console",
			"Perpetua",
			"Dialog.bold",
			"Arial Bold Italic"
		};
				
		ObjectMapper om = new ObjectMapper();
		
		for (String testFontString : testFontStrings) {
			System.out.println(testFontString + "\t" + om.writeValueAsString(convertFont(testFontString)));
		}
	}
}