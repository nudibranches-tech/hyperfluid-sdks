// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type BucketTagsView, BucketTagsViewSerializer } from "./bucketTagsView.js";
import { type ResourceOrigin, ResourceOriginSerializer } from "./resourceOrigin.js";

export interface HfBucketView {
  /** RFC 3339 timestamp of when the HFBucket CR was created in the cluster. */
  createdAt?: string | null | undefined;
  /**
   * True once the bucket is being deleted (the HFBucket has a
   * `deletionTimestamp`) and the operator's finalizer has not let it go
   * yet: whatever `ready` says, the bucket is on its way out.
   */
  deleting?: boolean | undefined;
  harborName: string;
  name: string;
  namespace: string;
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
  /** True when the operator has marked the bucket as Ready in `.status`. */
  ready: boolean;
  /**
   * The `Ready` condition's reason (`BucketProvisioned`, `NotGranted`,
   * `Conflict`, `BackendNotReady`, ...), so a caller can tell a refused
   * bucket from one still provisioning.
   */
  readyReason?: string | null | undefined;
  source?: ResourceOrigin | null | undefined;
  statusMessage?: string | null | undefined;
  tags?: BucketTagsView | undefined;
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

/** Converts `HfBucketView` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfBucketViewSerializer = {
  parse(json: any, path = "$"): HfBucketView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "deleting",
        "harbor_name",
        "name",
        "namespace",
        "read_only",
        "read_only_reason",
        "read_only_reason_code",
        "ready",
        "ready_reason",
        "source",
        "status_message",
        "tags",
        "zone_id",
        "zone_name",
        "zone_tier",
      ]),
      createdAt:
        json["created_at"] != null
          ? decodeString(json["created_at"], path, "created_at")
          : json["created_at"],
      deleting:
        json["deleting"] != null
          ? decodeBoolean(json["deleting"], path, "deleting")
          : undefined,
      harborName: decodeString(json["harbor_name"], path, "harbor_name"),
      name: decodeString(json["name"], path, "name"),
      namespace: decodeString(json["namespace"], path, "namespace"),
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
      source:
        json["source"] != null
          ? ResourceOriginSerializer.parse(json["source"], decodePath(path, "source"))
          : json["source"],
      statusMessage:
        json["status_message"] != null
          ? decodeString(json["status_message"], path, "status_message")
          : json["status_message"],
      tags:
        json["tags"] != null
          ? BucketTagsViewSerializer.parse(json["tags"], decodePath(path, "tags"))
          : undefined,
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

  serialize(value: HfBucketView): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "deleting",
        "harborName",
        "name",
        "namespace",
        "readOnly",
        "readOnlyReason",
        "readOnlyReasonCode",
        "ready",
        "readyReason",
        "source",
        "statusMessage",
        "tags",
        "zoneId",
        "zoneName",
        "zoneTier",
      ]),
      created_at: value.createdAt,
      deleting: value.deleting,
      harbor_name: value.harborName,
      name: value.name,
      namespace: value.namespace,
      read_only: value.readOnly,
      read_only_reason: value.readOnlyReason,
      read_only_reason_code: value.readOnlyReasonCode,
      ready: value.ready,
      ready_reason: value.readyReason,
      source:
        value.source != null
          ? ResourceOriginSerializer.serialize(value.source)
          : value.source,
      status_message: value.statusMessage,
      tags:
        value.tags != null ? BucketTagsViewSerializer.serialize(value.tags) : undefined,
      zone_id: value.zoneId,
      zone_name: value.zoneName,
      zone_tier: value.zoneTier,
    };
  },
};
