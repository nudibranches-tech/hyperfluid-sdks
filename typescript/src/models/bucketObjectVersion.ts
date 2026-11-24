// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One version of an object, or the delete marker a delete left in its place. */
export interface BucketObjectVersion {
  etag?: string | null | undefined;
  isDeleteMarker: boolean;
  /**
   * Whether this is what a plain read of the key answers. A latest delete
   * marker means the key reads as deleted.
   */
  isLatest: boolean;
  key: string;
  lastModified: string;
  /** Absent on a delete marker. */
  size?: number | null | undefined;
  /** `null` names the version written before versioning was enabled. */
  versionId: string;
}

/** Converts `BucketObjectVersion` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectVersionSerializer = {
  parse(json: any, path = "$"): BucketObjectVersion {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "etag",
        "is_delete_marker",
        "is_latest",
        "key",
        "last_modified",
        "size",
        "version_id",
      ]),
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      isDeleteMarker: decodeBoolean(json["is_delete_marker"], path, "is_delete_marker"),
      isLatest: decodeBoolean(json["is_latest"], path, "is_latest"),
      key: decodeString(json["key"], path, "key"),
      lastModified: decodeString(json["last_modified"], path, "last_modified"),
      size:
        json["size"] != null ? decodeInteger(json["size"], path, "size") : json["size"],
      versionId: decodeString(json["version_id"], path, "version_id"),
    };
  },

  serialize(value: BucketObjectVersion): any {
    return {
      ...extraProperties(value, [
        "etag",
        "isDeleteMarker",
        "isLatest",
        "key",
        "lastModified",
        "size",
        "versionId",
      ]),
      etag: value.etag,
      is_delete_marker: value.isDeleteMarker,
      is_latest: value.isLatest,
      key: value.key,
      last_modified: value.lastModified,
      size: value.size,
      version_id: value.versionId,
    };
  },
};
