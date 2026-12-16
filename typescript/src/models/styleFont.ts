// this file is @generated
import { decodeString } from "../decode.js";
/** A font of the allow-list (Google Fonts, sans-serif UI faces). Absent means the system stack. */
export const StyleFont = {
  Inter: "Inter",
  SourceSans3: "Source Sans 3",
  Roboto: "Roboto",
  OpenSans: "Open Sans",
  Lato: "Lato",
  NotoSans: "Noto Sans",
  IbmPlexSans: "IBM Plex Sans",
  WorkSans: "Work Sans",
  NunitoSans: "Nunito Sans",
  PublicSans: "Public Sans",
  AtkinsonHyperlegible: "Atkinson Hyperlegible",
  FiraSans: "Fira Sans",
  Lexend: "Lexend",
  Montserrat: "Montserrat",
  Poppins: "Poppins",
} as const;
export type StyleFont = (typeof StyleFont)[keyof typeof StyleFont];

/** Converts `StyleFont` values from (`parse`) and to (`serialize`) their JSON form. */
export const StyleFontSerializer = {
  parse(json: any, path = "$"): StyleFont {
    return decodeString(json, path) as StyleFont;
  },

  serialize(value: StyleFont | (string & {})): any {
    return value;
  },
};
