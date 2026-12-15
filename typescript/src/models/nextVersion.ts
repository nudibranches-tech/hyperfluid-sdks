// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type DraftSpec, DraftSpecSerializer } from "./draftSpec.js";
import { type DraftVersion, DraftVersionSerializer } from "./draftVersion.js";
/**
 * A later version kept with a product when its first version is built: the card the person saw
 * and the part of the draft it adds, until they ask for it.
 */
export interface NextVersion {
  spec: DraftSpec;
  version: DraftVersion;
}

/** Converts `NextVersion` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextVersionSerializer = {
  parse(json: any, path = "$"): NextVersion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["spec", "version"]),
      spec: DraftSpecSerializer.parse(json["spec"], decodePath(path, "spec")),
      version: DraftVersionSerializer.parse(json["version"], decodePath(path, "version")),
    };
  },

  serialize(value: NextVersion): any {
    return {
      ...extraProperties(value, ["spec", "version"]),
      spec: DraftSpecSerializer.serialize(value.spec),
      version: DraftVersionSerializer.serialize(value.version),
    };
  },
};
