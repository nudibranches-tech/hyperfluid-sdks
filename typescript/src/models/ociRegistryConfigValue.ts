// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodePath } from "../decode.js";
import { type OciRegistryAuth, OciRegistryAuthSerializer } from "./ociRegistryAuth.js";

export interface OciRegistryConfigValue {
  auths: { [key: string]: OciRegistryAuth };
}

/** Converts `OciRegistryConfigValue` values from (`parse`) and to (`serialize`) their JSON form. */
export const OciRegistryConfigValueSerializer = {
  parse(json: any, path = "$"): OciRegistryConfigValue {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["auths"]),
      auths: decodeMap(
        json["auths"],
        path,
        "auths",
        (entry: any, p: string, key: string) =>
          OciRegistryAuthSerializer.parse(entry, decodePath(p, key))
      ),
    };
  },

  serialize(value: OciRegistryConfigValue): any {
    return {
      ...extraProperties(value, ["auths"]),
      auths: Object.fromEntries(
        Object.entries(value.auths).map(([key, entry]) => [
          key,
          OciRegistryAuthSerializer.serialize(entry),
        ])
      ),
    };
  },
};
