// this file is @generated
import { extraProperties } from "../json.js";
import { type OciRegistryAuth, OciRegistryAuthSerializer } from "./ociRegistryAuth.js";

export interface OciRegistryConfigValue {
  auths: { [key: string]: OciRegistryAuth };
}

/** Converts `OciRegistryConfigValue` values from (`parse`) and to (`serialize`) their JSON form. */
export const OciRegistryConfigValueSerializer = {
  parse(json: any): OciRegistryConfigValue {
    return {
      ...extraProperties(json, ["auths"]),
      auths: Object.fromEntries(
        Object.entries(json["auths"]).map(([key, entry]: [string, any]) => [
          key,
          OciRegistryAuthSerializer.parse(entry),
        ])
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
