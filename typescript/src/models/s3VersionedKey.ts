// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An object version a versioned delete named, as the gateway records it. */
export interface S3VersionedKey {
  key: string;
  versionId: string;
}

/** Converts `S3VersionedKey` values from (`parse`) and to (`serialize`) their JSON form. */
export const S3VersionedKeySerializer = {
  parse(json: any, path = "$"): S3VersionedKey {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "version_id"]),
      key: decodeString(json["key"], path, "key"),
      versionId: decodeString(json["version_id"], path, "version_id"),
    };
  },

  serialize(value: S3VersionedKey): any {
    return {
      ...extraProperties(value, ["key", "versionId"]),
      key: value.key,
      version_id: value.versionId,
    };
  },
};
