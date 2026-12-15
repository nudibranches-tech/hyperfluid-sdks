// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** A locale key a declared language lacks, or a Term that does not say a declared language. */
export interface TranslationMissing {
  /** The locale key; absent for a Term. */
  key?: string | null | undefined;
  language: string;
  /** The Screens whose renders show the key's text, when known. */
  screens: string[];
  /** The Term id; absent for a locale key. */
  term?: string | null | undefined;
}

/** Converts `TranslationMissing` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranslationMissingSerializer = {
  parse(json: any, path = "$"): TranslationMissing {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "language", "screens", "term"]),
      key: json["key"] != null ? decodeString(json["key"], path, "key") : json["key"],
      language: decodeString(json["language"], path, "language"),
      screens: decodeList(
        json["screens"],
        path,
        "screens",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      term:
        json["term"] != null ? decodeString(json["term"], path, "term") : json["term"],
    };
  },

  serialize(value: TranslationMissing): any {
    return {
      ...extraProperties(value, ["key", "language", "screens", "term"]),
      key: value.key,
      language: value.language,
      screens: value.screens,
      term: value.term,
    };
  },
};
