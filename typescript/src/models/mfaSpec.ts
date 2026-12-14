// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type MfaMode, MfaModeSerializer } from "./mfaMode.js";

export interface MfaSpec {
  mode?: MfaMode | null | undefined;
}

/** Converts `MfaSpec` values from (`parse`) and to (`serialize`) their JSON form. */
export const MfaSpecSerializer = {
  parse(json: any, path = "$"): MfaSpec {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["mode"]),
      mode:
        json["mode"] != null
          ? MfaModeSerializer.parse(json["mode"], decodePath(path, "mode"))
          : json["mode"],
    };
  },

  serialize(value: MfaSpec): any {
    return {
      ...extraProperties(value, ["mode"]),
      mode: value.mode != null ? MfaModeSerializer.serialize(value.mode) : value.mode,
    };
  },
};
