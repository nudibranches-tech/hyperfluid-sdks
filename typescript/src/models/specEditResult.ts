// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type ChangeView, ChangeViewSerializer } from "./changeView.js";

export interface SpecEditResult {
  change: ChangeView;
  /** The edits opened a new draft. */
  created: boolean;
}

/** Converts `SpecEditResult` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpecEditResultSerializer = {
  parse(json: any, path = "$"): SpecEditResult {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["change", "created"]),
      change: ChangeViewSerializer.parse(json["change"], decodePath(path, "change")),
      created: decodeBoolean(json["created"], path, "created"),
    };
  },

  serialize(value: SpecEditResult): any {
    return {
      ...extraProperties(value, ["change", "created"]),
      change: ChangeViewSerializer.serialize(value.change),
      created: value.created,
    };
  },
};
