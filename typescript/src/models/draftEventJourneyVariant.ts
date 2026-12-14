// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type Journey, JourneySerializer } from "./journey.js";
/** The ordered steps a Role takes. `journey` is absent for a remove. */
export interface DraftEventJourneyVariant {
  id: string;
  journey?: Journey | null | undefined;
  op: EditOp | (string & {});
  type: "journey";
}

/** Converts `DraftEventJourneyVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventJourneyVariantSerializer = {
  parse(json: any, path = "$"): DraftEventJourneyVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "journey", "op", "type"]),
      id: decodeString(json["id"], path, "id"),
      journey:
        json["journey"] != null
          ? JourneySerializer.parse(json["journey"], decodePath(path, "journey"))
          : json["journey"],
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "journey")
          : "journey",
    };
  },

  serialize(value: DraftEventJourneyVariant): any {
    return {
      ...extraProperties(value, ["id", "journey", "op", "type"]),
      id: value.id,
      journey:
        value.journey != null
          ? JourneySerializer.serialize(value.journey)
          : value.journey,
      op: EditOpSerializer.serialize(value.op),
      type: value.type ?? "journey",
    };
  },
};
