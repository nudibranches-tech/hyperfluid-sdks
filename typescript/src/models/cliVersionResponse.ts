// this file is @generated
import { extraProperties } from "../json.js";

export interface CliVersionResponse {
  version: string;
}

/** Converts `CliVersionResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CliVersionResponseSerializer = {
  parse(json: any): CliVersionResponse {
    return {
      ...extraProperties(json, ["version"]),
      version: json["version"],
    };
  },

  serialize(value: CliVersionResponse): any {
    return {
      ...extraProperties(value, ["version"]),
      version: value.version,
    };
  },
};
