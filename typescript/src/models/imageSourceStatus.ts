// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type AvailableImage, AvailableImageSerializer } from "./availableImage.js";
import { type ResolvedImage, ResolvedImageSerializer } from "./resolvedImage.js";
/**
 * Current state of a Git image source. History lives in the console
 * database, never here.
 */
export interface ImageSourceStatus {
  available?: AvailableImage | null | undefined;
  /** sha256 of the resolved entry; only a change rolls the app out. */
  entryHash?: string | null | undefined;
  /** Why the last check failed. Cleared by the next successful one. */
  error?: string | null | undefined;
  /** ETag sent as `If-None-Match` on the next check. */
  etag?: string | null | undefined;
  /** Provider blob SHA of the whole file. */
  fileSha?: string | null | undefined;
  /** Last time `entryHash` changed and the app rolled out (RFC 3339). */
  lastAppliedAt?: string | null | undefined;
  /** Last check attempt (RFC 3339), successful or not. */
  lastAttemptAt?: string | null | undefined;
  /**
   * `hyperfluid.nudibranches.tech/check-requested-at` annotation the
   * operator last acted on.
   */
  lastObservedCheckRequestedAt?: string | null | undefined;
  /**
   * `hyperfluid.nudibranches.tech/sync-requested-at` annotation the
   * operator last acted on.
   */
  lastObservedSyncRequestedAt?: string | null | undefined;
  /** Last successful check (RFC 3339), changed or not. */
  lastSyncedAt?: string | null | undefined;
  resolved?: ResolvedImage | null | undefined;
  /** Branch name, or the tag the pattern selected. */
  resolvedRef?: string | null | undefined;
  /** Commit the applied entry came from. */
  revision?: string | null | undefined;
  /**
   * Why the source is checked as manual although it asks for automatic
   * sync, e.g. the organization turned automatic sync off.
   */
  syncPolicyReason?: string | null | undefined;
}

/** Converts `ImageSourceStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageSourceStatusSerializer = {
  parse(json: any, path = "$"): ImageSourceStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "entryHash",
        "error",
        "etag",
        "fileSha",
        "lastAppliedAt",
        "lastAttemptAt",
        "lastObservedCheckRequestedAt",
        "lastObservedSyncRequestedAt",
        "lastSyncedAt",
        "resolved",
        "resolvedRef",
        "revision",
        "syncPolicyReason",
      ]),
      available:
        json["available"] != null
          ? AvailableImageSerializer.parse(
              json["available"],
              decodePath(path, "available")
            )
          : json["available"],
      entryHash:
        json["entryHash"] != null
          ? decodeString(json["entryHash"], path, "entryHash")
          : json["entryHash"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      fileSha:
        json["fileSha"] != null
          ? decodeString(json["fileSha"], path, "fileSha")
          : json["fileSha"],
      lastAppliedAt:
        json["lastAppliedAt"] != null
          ? decodeString(json["lastAppliedAt"], path, "lastAppliedAt")
          : json["lastAppliedAt"],
      lastAttemptAt:
        json["lastAttemptAt"] != null
          ? decodeString(json["lastAttemptAt"], path, "lastAttemptAt")
          : json["lastAttemptAt"],
      lastObservedCheckRequestedAt:
        json["lastObservedCheckRequestedAt"] != null
          ? decodeString(
              json["lastObservedCheckRequestedAt"],
              path,
              "lastObservedCheckRequestedAt"
            )
          : json["lastObservedCheckRequestedAt"],
      lastObservedSyncRequestedAt:
        json["lastObservedSyncRequestedAt"] != null
          ? decodeString(
              json["lastObservedSyncRequestedAt"],
              path,
              "lastObservedSyncRequestedAt"
            )
          : json["lastObservedSyncRequestedAt"],
      lastSyncedAt:
        json["lastSyncedAt"] != null
          ? decodeString(json["lastSyncedAt"], path, "lastSyncedAt")
          : json["lastSyncedAt"],
      resolved:
        json["resolved"] != null
          ? ResolvedImageSerializer.parse(json["resolved"], decodePath(path, "resolved"))
          : json["resolved"],
      resolvedRef:
        json["resolvedRef"] != null
          ? decodeString(json["resolvedRef"], path, "resolvedRef")
          : json["resolvedRef"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
      syncPolicyReason:
        json["syncPolicyReason"] != null
          ? decodeString(json["syncPolicyReason"], path, "syncPolicyReason")
          : json["syncPolicyReason"],
    };
  },

  serialize(value: ImageSourceStatus): any {
    return {
      ...extraProperties(value, [
        "available",
        "entryHash",
        "error",
        "etag",
        "fileSha",
        "lastAppliedAt",
        "lastAttemptAt",
        "lastObservedCheckRequestedAt",
        "lastObservedSyncRequestedAt",
        "lastSyncedAt",
        "resolved",
        "resolvedRef",
        "revision",
        "syncPolicyReason",
      ]),
      available:
        value.available != null
          ? AvailableImageSerializer.serialize(value.available)
          : value.available,
      entryHash: value.entryHash,
      error: value.error,
      etag: value.etag,
      fileSha: value.fileSha,
      lastAppliedAt: value.lastAppliedAt,
      lastAttemptAt: value.lastAttemptAt,
      lastObservedCheckRequestedAt: value.lastObservedCheckRequestedAt,
      lastObservedSyncRequestedAt: value.lastObservedSyncRequestedAt,
      lastSyncedAt: value.lastSyncedAt,
      resolved:
        value.resolved != null
          ? ResolvedImageSerializer.serialize(value.resolved)
          : value.resolved,
      resolvedRef: value.resolvedRef,
      revision: value.revision,
      syncPolicyReason: value.syncPolicyReason,
    };
  },
};
