// this file is @generated
import { decodeString } from "../decode.js";

export const Configuration = {
  Standalone: "standalone",
  HighAvailability: "high-availability",
} as const;
export type Configuration =
  | (typeof Configuration)[keyof typeof Configuration]
  | (string & {});

/** Converts `Configuration` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConfigurationSerializer = {
  parse(json: any, path = "$"): Configuration {
    return decodeString(json, path);
  },

  serialize(value: Configuration): any {
    return value;
  },
};
