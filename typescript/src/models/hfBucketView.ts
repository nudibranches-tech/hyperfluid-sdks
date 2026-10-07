// this file is @generated
import { extraProperties } from "../json.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

export interface HfBucketView {
  /** RFC 3339 timestamp of when the HFBucket CR was created in the cluster. */
  createdAt?: string | null | undefined;
  harborName: string;
  name: string;
  namespace: string;
  /** True when the operator has marked the bucket as Ready in `.status`. */
  ready: boolean;
  source?: ResourceOrigin | null | undefined;
  statusMessage?: string | null | undefined;
  /** Storage zone the bucket lives in (`"default"` for the primary). */
  zoneId: string;
}

/** Converts `HfBucketView` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfBucketViewSerializer = {
  parse(json: any): HfBucketView {
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_name",
        "name",
        "namespace",
        "ready",
        "source",
        "status_message",
        "zone_id",
      ]),
      createdAt: json["created_at"],
      harborName: json["harbor_name"],
      name: json["name"],
      namespace: json["namespace"],
      ready: json["ready"],
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"])
          : json["source"],
      statusMessage: json["status_message"],
      zoneId: json["zone_id"],
    };
  },

  serialize(value: HfBucketView): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "harborName",
        "name",
        "namespace",
        "ready",
        "source",
        "statusMessage",
        "zoneId",
      ]),
      created_at: value.createdAt,
      harbor_name: value.harborName,
      name: value.name,
      namespace: value.namespace,
      ready: value.ready,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      status_message: value.statusMessage,
      zone_id: value.zoneId,
    };
  },
};
