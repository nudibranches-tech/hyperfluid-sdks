// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EligibilityVia, EligibilityViaSerializer } from "./eligibilityVia.js";

export interface EligibilitySource {
  /** The role or group name; the permission key for a direct grant. */
  name: string;
  via: EligibilityVia | (string & {});
}

/** Converts `EligibilitySource` values from (`parse`) and to (`serialize`) their JSON form. */
export const EligibilitySourceSerializer = {
  parse(json: any, path = "$"): EligibilitySource {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "via"]),
      name: decodeString(json["name"], path, "name"),
      via: EligibilityViaSerializer.parse(json["via"], decodePath(path, "via")),
    };
  },

  serialize(value: EligibilitySource): any {
    return {
      ...extraProperties(value, ["name", "via"]),
      name: value.name,
      via: EligibilityViaSerializer.serialize(value.via),
    };
  },
};
