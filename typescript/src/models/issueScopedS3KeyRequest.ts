// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ScopedBucketRequest,
  ScopedBucketRequestSerializer,
} from "./scopedBucketRequest.js";

export interface IssueScopedS3KeyRequest {
  label?: string | null | undefined;
  /**
   * The S3 verbs to grant, shared across every bucket in `scopes`, as
   * permission keys (e.g. `bucket:read_objects`). Must be a non-empty subset
   * of the data-plane verbs; control-plane verbs are refused.
   */
  permissions: string[];
  /**
   * The buckets (and, per bucket, optional prefixes within it) the key is
   * confined to. At least one is required. Every bucket here is resolved
   * under the SAME gateway target (see `issue_scoped_s3_key`'s doc comment)
   * -- one zone, one Ceph tenant -- so they must all live in that one zone;
   * the frontend enforces this by only offering same-zone buckets.
   */
  scopes: ScopedBucketRequest[];
  zoneId?: string | null | undefined;
}

/** Converts `IssueScopedS3KeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const IssueScopedS3KeyRequestSerializer = {
  parse(json: any, path = "$"): IssueScopedS3KeyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["label", "permissions", "scopes", "zone_id"]),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      permissions: decodeList(
        json["permissions"],
        path,
        "permissions",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      scopes: decodeList(
        json["scopes"],
        path,
        "scopes",
        (item: any, p: string, i: number) =>
          ScopedBucketRequestSerializer.parse(item, decodePath(p, i))
      ),
      zoneId:
        json["zone_id"] != null
          ? decodeString(json["zone_id"], path, "zone_id")
          : json["zone_id"],
    };
  },

  serialize(value: IssueScopedS3KeyRequest): any {
    return {
      ...extraProperties(value, ["label", "permissions", "scopes", "zoneId"]),
      label: value.label,
      permissions: value.permissions,
      scopes: value.scopes.map((item: any) =>
        ScopedBucketRequestSerializer.serialize(item)
      ),
      zone_id: value.zoneId,
    };
  },
};
