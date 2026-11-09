// this file is @generated
import { decodeString } from "../decode.js";

export const Configuration = {
  Standalone: "standalone",
  HighAvailability: "high-availability",
} as const;
export type Configuration = (typeof Configuration)[keyof typeof Configuration];

/** Converts `Configuration` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigurationSerializer = {
  parse(json: any, path = "$"): Configuration {
    return decodeString(json, path) as Configuration;
  },

  serialize(value: Configuration | (string & {})): any {
    return value;
  },
};
