// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CliVersionResponse {
  version: string;
}

/** Converts `CliVersionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CliVersionResponseSerializer = {
  parse(json: any, path = "$"): CliVersionResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["version"]),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: CliVersionResponse): any {
    return {
      ...extraProperties(value, ["version"]),
      version: value.version,
    };
  },
};
