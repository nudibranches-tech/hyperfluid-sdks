// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type NoteSource, NoteSourceSerializer } from "./noteSource.js";
/** What only the AI or a person can say: never a badge. */
export interface ReviewNote {
  /** Item keys it is about. */
  about: string[];
  id: string;
  source: NoteSource | (string & {});
  text: string;
}

/** Converts `ReviewNote` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReviewNoteSerializer = {
  parse(json: any, path = "$"): ReviewNote {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["about", "id", "source", "text"]),
      about: decodeList(json["about"], path, "about", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      id: decodeString(json["id"], path, "id"),
      source: NoteSourceSerializer.parse(json["source"], decodePath(path, "source")),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: ReviewNote): any {
    return {
      ...extraProperties(value, ["about", "id", "source", "text"]),
      about: value.about,
      id: value.id,
      source: NoteSourceSerializer.serialize(value.source),
      text: value.text,
    };
  },
};
