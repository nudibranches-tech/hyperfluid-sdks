// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ScanSummary, ScanSummarySerializer } from "./scanSummary.js";
/** One manifest a proxy cached, with where it came from. */
export interface RegistryProxyImageResponse {
  digest: string;
  firstSyncedAt: Date;
  lastSyncedAt: Date;
  /** The reference that pulls it through the platform registry. */
  pullReference: string;
  /** Repository path on the upstream (`library/nginx`). */
  repository: string;
  scan?: ScanSummary | null | undefined;
  /** `pull` (a client pulled it) or `mirror` (the warm-up fetched it). */
  source: string;
  /** Last tag it was reached by; absent when only ever pulled by digest. */
  tag?: string | null | undefined;
  /** Where it comes from: `docker.io/library/nginx:1.27`. */
  upstreamReference: string;
}

/** Converts `RegistryProxyImageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProxyImageResponseSerializer = {
  parse(json: any, path = "$"): RegistryProxyImageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "digest",
        "first_synced_at",
        "last_synced_at",
        "pull_reference",
        "repository",
        "scan",
        "source",
        "tag",
        "upstream_reference",
      ]),
      digest: decodeString(json["digest"], path, "digest"),
      firstSyncedAt: decodeDateTime(json["first_synced_at"], path, "first_synced_at"),
      lastSyncedAt: decodeDateTime(json["last_synced_at"], path, "last_synced_at"),
      pullReference: decodeString(json["pull_reference"], path, "pull_reference"),
      repository: decodeString(json["repository"], path, "repository"),
      scan:
        json["scan"] != null
          ? ScanSummarySerializer.parse(json["scan"], decodePath(path, "scan"))
          : json["scan"],
      source: decodeString(json["source"], path, "source"),
      tag: json["tag"] != null ? decodeString(json["tag"], path, "tag") : json["tag"],
      upstreamReference: decodeString(
        json["upstream_reference"],
        path,
        "upstream_reference"
      ),
    };
  },

  serialize(value: RegistryProxyImageResponse): any {
    return {
      ...extraProperties(value, [
        "digest",
        "firstSyncedAt",
        "lastSyncedAt",
        "pullReference",
        "repository",
        "scan",
        "source",
        "tag",
        "upstreamReference",
      ]),
      digest: value.digest,
      first_synced_at: value.firstSyncedAt,
      last_synced_at: value.lastSyncedAt,
      pull_reference: value.pullReference,
      repository: value.repository,
      scan: value.scan != null ? ScanSummarySerializer.serialize(value.scan) : value.scan,
      source: value.source,
      tag: value.tag,
      upstream_reference: value.upstreamReference,
    };
  },
};
