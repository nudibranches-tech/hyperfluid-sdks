// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One image to keep warm in a proxy's cache. */
export interface MirrorImageBody {
  /** Tag or digest to pre-sync (`16`, `sha256:...`). */
  reference: string;
  /** Repository path on the upstream (`library/postgres`). */
  repository: string;
}

/** Converts `MirrorImageBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const MirrorImageBodySerializer = {
  parse(json: any, path = "$"): MirrorImageBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reference", "repository"]),
      reference: decodeString(json["reference"], path, "reference"),
      repository: decodeString(json["repository"], path, "repository"),
    };
  },

  serialize(value: MirrorImageBody): any {
    return {
      ...extraProperties(value, ["reference", "repository"]),
      reference: value.reference,
      repository: value.repository,
    };
  },
};
