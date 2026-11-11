// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExtensionEnsure, ExtensionEnsureSerializer } from "./extensionEnsure.js";
/** One entry of the declared list. */
export interface ExtensionRequestItem {
  ensure?: ExtensionEnsure | null | undefined;
  /** An extension of the platform catalog. */
  name: string;
  /** Version to install or update to; omitted means the image's. */
  version?: string | null | undefined;
}

/** Converts `ExtensionRequestItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExtensionRequestItemSerializer = {
  parse(json: any, path = "$"): ExtensionRequestItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ensure", "name", "version"]),
      ensure:
        json["ensure"] != null
          ? ExtensionEnsureSerializer.parse(json["ensure"], decodePath(path, "ensure"))
          : json["ensure"],
      name: decodeString(json["name"], path, "name"),
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: ExtensionRequestItem): any {
    return {
      ...extraProperties(value, ["ensure", "name", "version"]),
      ensure:
        value.ensure != null
          ? ExtensionEnsureSerializer.serialize(value.ensure)
          : value.ensure,
      name: value.name,
      version: value.version,
    };
  },
};
