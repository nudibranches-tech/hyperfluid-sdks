// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type StyleValues, StyleValuesSerializer } from "./styleValues.js";
/** Replaces the draft's values, as the caller saw it at `revision` (0: no row yet). */
export interface SaveStyleDraft {
  revision: number;
  values: StyleValues;
}

/** Converts `SaveStyleDraft` values from (`parse`) and to (`serialize`) their JSON form. */
export const SaveStyleDraftSerializer = {
  parse(json: any, path = "$"): SaveStyleDraft {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["revision", "values"]),
      revision: decodeInteger(json["revision"], path, "revision"),
      values: StyleValuesSerializer.parse(json["values"], decodePath(path, "values")),
    };
  },

  serialize(value: SaveStyleDraft): any {
    return {
      ...extraProperties(value, ["revision", "values"]),
      revision: value.revision,
      values: StyleValuesSerializer.serialize(value.values),
    };
  },
};
