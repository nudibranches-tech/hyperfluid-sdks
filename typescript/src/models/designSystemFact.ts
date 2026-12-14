// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The design system `yggdrasil.yaml` names, and the newer version the platform offers. */
export interface DesignSystemFact {
  available?: string | null | undefined;
  id: string;
  name: string;
  version: string;
}

/** Converts `DesignSystemFact` values from (`parse`) and to (`serialize`) their JSON form. */
export const DesignSystemFactSerializer = {
  parse(json: any, path = "$"): DesignSystemFact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available", "id", "name", "version"]),
      available:
        json["available"] != null
          ? decodeString(json["available"], path, "available")
          : json["available"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      version: decodeString(json["version"], path, "version"),
    };
  },

  serialize(value: DesignSystemFact): any {
    return {
      ...extraProperties(value, ["available", "id", "name", "version"]),
      available: value.available,
      id: value.id,
      name: value.name,
      version: value.version,
    };
  },
};
