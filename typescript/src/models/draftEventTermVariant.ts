// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type Term, TermSerializer } from "./term.js";
/** A word of the product. `term` is absent for a remove. */
export interface DraftEventTermVariant {
  id: string;
  op: EditOp | (string & {});
  term?: Term | null | undefined;
  type: "term";
}

/** Converts `DraftEventTermVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventTermVariantSerializer = {
  parse(json: any, path = "$"): DraftEventTermVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "op", "term", "type"]),
      id: decodeString(json["id"], path, "id"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      term:
        json["term"] != null
          ? TermSerializer.parse(json["term"], decodePath(path, "term"))
          : json["term"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "term")
          : "term",
    };
  },

  serialize(value: DraftEventTermVariant): any {
    return {
      ...extraProperties(value, ["id", "op", "term", "type"]),
      id: value.id,
      op: EditOpSerializer.serialize(value.op),
      term: value.term != null ? TermSerializer.serialize(value.term) : value.term,
      type: value.type ?? "term",
    };
  },
};
