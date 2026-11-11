// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ExtensionEnsure, ExtensionEnsureSerializer } from "./extensionEnsure.js";
/** What the tenant declared for one extension. */
export interface DeclaredExtension {
  ensure: ExtensionEnsure | (string & {});
  /** Pinned version; absent when the tenant takes the image's. */
  version?: string | null | undefined;
}

/** Converts `DeclaredExtension` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredExtensionSerializer = {
  parse(json: any, path = "$"): DeclaredExtension {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ensure", "version"]),
      ensure: ExtensionEnsureSerializer.parse(json["ensure"], decodePath(path, "ensure")),
      version:
        json["version"] != null
          ? decodeString(json["version"], path, "version")
          : json["version"],
    };
  },

  serialize(value: DeclaredExtension): any {
    return {
      ...extraProperties(value, ["ensure", "version"]),
      ensure: ExtensionEnsureSerializer.serialize(value.ensure),
      version: value.version,
    };
  },
};
