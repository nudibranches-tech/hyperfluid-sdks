// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BucketTagsView, BucketTagsViewSerializer } from "./bucketTagsView.js";
import {
  type ConfigAppliedView,
  ConfigAppliedViewSerializer,
} from "./configAppliedView.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

export interface HfBucketDetail {
  /**
   * The bucket is under Object Lock and the platform backs up its backend
   * (`Managed` coverage), but that copy keeps neither the retention, the
   * legal holds nor the previous versions: a restore would not be locked
   * as the bucket is. False for a bucket the platform does not back up.
   */
  backupLockMetadataNotPreserved?: boolean | undefined;
  /**
   * Tenant-prefixed bucket name materialized by the operator on RGW
   * (i.e. `.status.bucket_name`). Equals `name` for non-prefixed
   * deployments; surfaced separately so the UI can show what the
   * underlying object store actually sees. `None` while the operator
   * has not yet stamped the status field.
   */
  bucketName?: string | null | undefined;
  configApplied: ConfigAppliedView;
  createdAt: string;
  /**
   * True once the bucket is being deleted (the HFBucket has a
   * `deletionTimestamp`) and the operator's finalizer has not let it go
   * yet: whatever `ready` says, the bucket is on its way out.
   */
  deleting?: boolean | undefined;
  /** External HTTPS S3 endpoint URL clients use to reach this bucket. */
  endpoint?: string | null | undefined;
  /** True when writes are administratively frozen on this bucket. */
  freezeWrites: boolean;
  harborName: string;
  name: string;
  /** Object count from the same reading. `None` likewise. */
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
  /**
   * True when the bucket's grant on its backend is gone (ADR-0048 D4, the
   * HFBucket's `GrantRevoked` condition): the bucket is kept and readable,
   * but writes are refused and nothing new is created on it.
   */
  readOnly?: boolean | undefined;
  /**
   * Why the bucket is read-only: the `GrantRevoked` condition's message,
   * in the operator's words (it names CRD fields). Secondary detail: a
   * tenant-facing UI words `read_only_reason_code` instead.
   */
  readOnlyReason?: string | null | undefined;
  /**
   * The `GrantRevoked` condition's reason, a stable code for why the
   * bucket is read-only: `NoGrant`, `HarborNotGranted`, `DuplicateGrant`,
   * `BackendNotFound`, `PlatformBackend`, `SharedIsolationNotAccepted`
   * (the operator's `GrantRefusal` reasons), or `GrantRevoked` when it
   * gave none.
   */
  readOnlyReasonCode?: string | null | undefined;
  ready: boolean;
  /**
   * The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
   * `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
   * bucket from one still provisioning.
   */
  readyReason?: string | null | undefined;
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
   * Bytes the bucket holds on its backend, unfinished multipart uploads
   * and noncurrent versions included, as the platform's usage sweep last
   * read it (every 15 minutes). `None` until the bucket has a reading less
   * than an hour old.
   */
  sizeBytes?: number | null | undefined;
  source?: ResourceOrigin | null | undefined;
  statusMessage?: string | null | undefined;
  tags: BucketTagsView;
  /** Storage zone the bucket lives in (`"default"` for the primary). */
  zoneId: string;
  /**
   * The zone's display name, from the backend catalogue — present even
   * while the zone is not granted (and so absent from the zone list).
   * `None` when no backend serves the zone any more.
   */
  zoneName?: string | null | undefined;
  /**
   * The zone backend's free-form tier label (`spec.tier`), from the same
   * catalogue; `None` when it has none or no backend serves the zone.
   */
  zoneTier?: string | null | undefined;
}

/** Converts `HfBucketDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfBucketDetailSerializer = {
  parse(json: any, path = "$"): HfBucketDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backup_lock_metadata_not_preserved",
        "bucket_name",
        "config_applied",
        "created_at",
        "deleting",
        "endpoint",
        "freeze_writes",
        "harbor_name",
        "name",
        "object_count",
        "quota_gb",
        "quota_is_default",
        "read_only",
        "read_only_reason",
        "read_only_reason_code",
        "ready",
        "ready_reason",
        "region",
        "s3_gateway_enabled",
        "size_bytes",
        "source",
        "status_message",
        "tags",
        "zone_id",
        "zone_name",
        "zone_tier",
      ]),
      backupLockMetadataNotPreserved:
        json["backup_lock_metadata_not_preserved"] != null
          ? decodeBoolean(
              json["backup_lock_metadata_not_preserved"],
              path,
              "backup_lock_metadata_not_preserved"
            )
          : undefined,
      bucketName:
        json["bucket_name"] != null
          ? decodeString(json["bucket_name"], path, "bucket_name")
          : json["bucket_name"],
      configApplied: ConfigAppliedViewSerializer.parse(
        json["config_applied"],
        decodePath(path, "config_applied")
      ),
      createdAt: decodeString(json["created_at"], path, "created_at"),
      deleting:
        json["deleting"] != null
          ? decodeBoolean(json["deleting"], path, "deleting")
          : undefined,
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      freezeWrites: decodeBoolean(json["freeze_writes"], path, "freeze_writes"),
      harborName: decodeString(json["harbor_name"], path, "harbor_name"),
      name: decodeString(json["name"], path, "name"),
      objectCount:
        json["object_count"] != null
          ? decodeInteger(json["object_count"], path, "object_count")
          : json["object_count"],
      quotaGb:
        json["quota_gb"] != null
          ? decodeInteger(json["quota_gb"], path, "quota_gb")
          : json["quota_gb"],
      quotaIsDefault: decodeBoolean(json["quota_is_default"], path, "quota_is_default"),
      readOnly:
        json["read_only"] != null
          ? decodeBoolean(json["read_only"], path, "read_only")
          : undefined,
      readOnlyReason:
        json["read_only_reason"] != null
          ? decodeString(json["read_only_reason"], path, "read_only_reason")
          : json["read_only_reason"],
      readOnlyReasonCode:
        json["read_only_reason_code"] != null
          ? decodeString(json["read_only_reason_code"], path, "read_only_reason_code")
          : json["read_only_reason_code"],
      ready: decodeBoolean(json["ready"], path, "ready"),
      readyReason:
        json["ready_reason"] != null
          ? decodeString(json["ready_reason"], path, "ready_reason")
          : json["ready_reason"],
      region: decodeString(json["region"], path, "region"),
      s3GatewayEnabled: decodeBoolean(
        json["s3_gateway_enabled"],
        path,
        "s3_gateway_enabled"
      ),
      sizeBytes:
        json["size_bytes"] != null
          ? decodeInteger(json["size_bytes"], path, "size_bytes")
          : json["size_bytes"],
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"], decodePath(path, "source"))
          : json["source"],
      statusMessage:
        json["status_message"] != null
          ? decodeString(json["status_message"], path, "status_message")
          : json["status_message"],
      tags: BucketTagsViewSerializer.parse(json["tags"], decodePath(path, "tags")),
      zoneId: decodeString(json["zone_id"], path, "zone_id"),
      zoneName:
        json["zone_name"] != null
          ? decodeString(json["zone_name"], path, "zone_name")
          : json["zone_name"],
      zoneTier:
        json["zone_tier"] != null
          ? decodeString(json["zone_tier"], path, "zone_tier")
          : json["zone_tier"],
    };
  },

  serialize(value: HfBucketDetail): any {
    return {
      ...extraProperties(value, [
        "backupLockMetadataNotPreserved",
        "bucketName",
        "configApplied",
        "createdAt",
        "deleting",
        "endpoint",
        "freezeWrites",
        "harborName",
        "name",
        "objectCount",
        "quotaGb",
        "quotaIsDefault",
        "readOnly",
        "readOnlyReason",
        "readOnlyReasonCode",
        "ready",
        "readyReason",
        "region",
        "s3GatewayEnabled",
        "sizeBytes",
        "source",
        "statusMessage",
        "tags",
        "zoneId",
        "zoneName",
        "zoneTier",
      ]),
      backup_lock_metadata_not_preserved: value.backupLockMetadataNotPreserved,
      bucket_name: value.bucketName,
      config_applied: ConfigAppliedViewSerializer.serialize(value.configApplied),
      created_at: value.createdAt,
      deleting: value.deleting,
      endpoint: value.endpoint,
      freeze_writes: value.freezeWrites,
      harbor_name: value.harborName,
      name: value.name,
      object_count: value.objectCount,
      quota_gb: value.quotaGb,
      quota_is_default: value.quotaIsDefault,
      read_only: value.readOnly,
      read_only_reason: value.readOnlyReason,
      read_only_reason_code: value.readOnlyReasonCode,
      ready: value.ready,
      ready_reason: value.readyReason,
      region: value.region,
      s3_gateway_enabled: value.s3GatewayEnabled,
      size_bytes: value.sizeBytes,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      status_message: value.statusMessage,
      tags: BucketTagsViewSerializer.serialize(value.tags),
      zone_id: value.zoneId,
      zone_name: value.zoneName,
      zone_tier: value.zoneTier,
    };
  },
};
