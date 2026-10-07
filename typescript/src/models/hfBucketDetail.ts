// this file is @generated
import { extraProperties } from "../json.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

export interface HfBucketDetail {
  /**
   * Tenant-prefixed bucket name materialized by the operator on RGW
   * (i.e. `.status.bucket_name`). Equals `name` for non-prefixed
   * deployments; surfaced separately so the UI can show what the
   * underlying object store actually sees. `None` while the operator
   * has not yet stamped the status field.
   */
  bucketName?: string | null | undefined;
  createdAt: string;
  /** External HTTPS S3 endpoint URL clients use to reach this bucket. */
  endpoint?: string | null | undefined;
  /** True when writes are administratively frozen on this bucket. */
  freezeWrites: boolean;
  harborName: string;
  name: string;
  /** Object count. `None` if storage stats are temporarily unavailable. */
  objectCount?: number | null | undefined;
  /**
   * Effective per-bucket quota in GB actually enforced on RGW: an explicit
   * `spec.quotaGb` override if set, otherwise the org-wide default. `None`
   * means no quota is enforced (genuinely unlimited).
   */
  quotaGb?: number | null | undefined;
  /**
   * True when `quota_gb` reflects the org-wide default rather than an
   * explicit per-bucket override (the bucket has no `spec.quotaGb` and
   * inherits `OrgStorage.defaultPerBucketQuotaGb`). Lets the UI show the
   * inherited value without pinning it as an override on save.
   */
  quotaIsDefault: boolean;
  ready: boolean;
  /**
   * S3-protocol region clients must sign with. This is the RGW zonegroup
   * `api_name` the backend signs SigV4 against (`"default"`), **not** a
   * physical location — surfaced so SDKs can be configured correctly.
   */
  region: string;
  /**
   * True when this bucket's zone runs an S3 gateway, i.e. when a session
   * could actually be minted for it. Resolved with the SAME predicate the
   * session endpoint enforces, so the console cannot offer a credential the
   * server would refuse — nor hide one it would grant.
   */
  s3GatewayEnabled: boolean;
  /**
   * Cumulative size in bytes. `None` if storage stats are temporarily
   * unavailable.
   */
  sizeBytes?: number | null | undefined;
  source?: ResourceOrigin | null | undefined;
  statusMessage?: string | null | undefined;
  /** Storage zone the bucket lives in (`"default"` for the primary). */
  zoneId: string;
}

/** Converts `HfBucketDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfBucketDetailSerializer = {
  parse(json: any): HfBucketDetail {
    return {
      ...extraProperties(json, [
        "bucket_name",
        "created_at",
        "endpoint",
        "freeze_writes",
        "harbor_name",
        "name",
        "object_count",
        "quota_gb",
        "quota_is_default",
        "ready",
        "region",
        "s3_gateway_enabled",
        "size_bytes",
        "source",
        "status_message",
        "zone_id",
      ]),
      bucketName: json["bucket_name"],
      createdAt: json["created_at"],
      endpoint: json["endpoint"],
      freezeWrites: json["freeze_writes"],
      harborName: json["harbor_name"],
      name: json["name"],
      objectCount: json["object_count"],
      quotaGb: json["quota_gb"],
      quotaIsDefault: json["quota_is_default"],
      ready: json["ready"],
      region: json["region"],
      s3GatewayEnabled: json["s3_gateway_enabled"],
      sizeBytes: json["size_bytes"],
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"])
          : json["source"],
      statusMessage: json["status_message"],
      zoneId: json["zone_id"],
    };
  },

  serialize(value: HfBucketDetail): any {
    return {
      ...extraProperties(value, [
        "bucketName",
        "createdAt",
        "endpoint",
        "freezeWrites",
        "harborName",
        "name",
        "objectCount",
        "quotaGb",
        "quotaIsDefault",
        "ready",
        "region",
        "s3GatewayEnabled",
        "sizeBytes",
        "source",
        "statusMessage",
        "zoneId",
      ]),
      bucket_name: value.bucketName,
      created_at: value.createdAt,
      endpoint: value.endpoint,
      freeze_writes: value.freezeWrites,
      harbor_name: value.harborName,
      name: value.name,
      object_count: value.objectCount,
      quota_gb: value.quotaGb,
      quota_is_default: value.quotaIsDefault,
      ready: value.ready,
      region: value.region,
      s3_gateway_enabled: value.s3GatewayEnabled,
      size_bytes: value.sizeBytes,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      status_message: value.statusMessage,
      zone_id: value.zoneId,
    };
  },
};
