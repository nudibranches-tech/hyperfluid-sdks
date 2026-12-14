// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeMap, decodeObject, decodeString } from "../decode.js";
/** A word of the product (`v<n>`, shown V-n): what it means and how each language says it. */
export interface Term {
  entity?: string | null | undefined;
  id: string;
  means?: string | undefined;
  /** Words never to use for it. */
  never?: string[] | undefined;
  /** The word per language code (`en: Batch`, `fr: Lot`). */
  say?: { [key: string]: string } | undefined;
  term: string;
}

/** Converts `Term` values from (`parse`) and to (`serialize`) their JSON form. */
export const TermSerializer = {
  parse(json: any, path = "$"): Term {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entity", "id", "means", "never", "say", "term"]),
      entity:
        json["entity"] != null
          ? decodeString(json["entity"], path, "entity")
          : json["entity"],
      id: decodeString(json["id"], path, "id"),
      means:
        json["means"] != null ? decodeString(json["means"], path, "means") : undefined,
      never:
        json["never"] != null
          ? decodeList(json["never"], path, "never", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      say:
        json["say"] != null
          ? decodeMap(json["say"], path, "say", (entry: any, p: string, key: string) =>
              decodeString(entry, p, key)
            )
          : undefined,
      term: decodeString(json["term"], path, "term"),
    };
  },

  serialize(value: Term): any {
    return {
      ...extraProperties(value, ["entity", "id", "means", "never", "say", "term"]),
      entity: value.entity,
      id: value.id,
      means: value.means,
      never: value.never,
      say: value.say,
      term: value.term,
    };
  },
};
