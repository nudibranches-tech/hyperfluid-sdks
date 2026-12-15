// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One field a save changed: `model`, from `claude-sonnet-4-5` to `claude-sonnet-5-5`. */
export interface SettingsChange {
  /** A key of [`rule`]. */
  field: string;
  from?: string | null | undefined;
  to?: string | null | undefined;
}

/** Converts `SettingsChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const SettingsChangeSerializer = {
  parse(json: any, path = "$"): SettingsChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["field", "from", "to"]),
      field: decodeString(json["field"], path, "field"),
      from:
        json["from"] != null ? decodeString(json["from"], path, "from") : json["from"],
      to: json["to"] != null ? decodeString(json["to"], path, "to") : json["to"],
    };
  },

  serialize(value: SettingsChange): any {
    return {
      ...extraProperties(value, ["field", "from", "to"]),
      field: value.field,
      from: value.from,
      to: value.to,
    };
  },
};
