// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import {
  type RegistryProjectUsageResponse,
  RegistryProjectUsageResponseSerializer,
} from "./registryProjectUsageResponse.js";
/** The per-harbor registry usage / quota read model. */
export interface RegistryUsageResponse {
  /**
   * Best-effort total size in bytes (`Σ config + layers` over visible tags).
   * **Approximate** — see `byte_usage_pending`.
   */
  approximateSizeBytes: number;
  /**
   * `true` while byte-level usage is approximate: it is summed from the manifests the caller can
   * see, and a layer shared by two projects counts twice. Show the size as approximate while
   * this is `true`.
   */
  byteUsagePending: boolean;
  /**
   * The quota enforced on the registry's storage, in bytes, whether set on
   * the registry or inherited. `null` when none is enforced, or when it
   * could not be read.
   */
  effectiveQuotaBytes?: number | null | undefined;
  /** Per-project rollup. */
  projects: RegistryProjectUsageResponse[];
  /**
   * The quota set on this registry, in GB. `null` means it inherits one:
   * `effective_quota_bytes` says which quota applies either way.
   */
  quotaLimitGb?: number | null | undefined;
  /**
   * The quota is reached: pushes are refused until storage is freed or the
   * quota is raised.
   */
  quotaReached?: boolean | undefined;
  /** Total repositories the caller can see (all projects of the environment). */
  repositoryCount: number;
  /**
   * What the registry's storage holds, in bytes, everything included (images
   * deleted but not yet garbage-collected too). This is what the quota is
   * checked against, measured every 15 minutes. `null` when there is no
   * recent measure.
   */
  storageUsedBytes?: number | null | undefined;
  /** Total tags across those repositories. */
  tagCount: number;
}

/** Converts `RegistryUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryUsageResponseSerializer = {
  parse(json: any, path = "$"): RegistryUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approximate_size_bytes",
        "byte_usage_pending",
        "effective_quota_bytes",
        "projects",
        "quota_limit_gb",
        "quota_reached",
        "repository_count",
        "storage_used_bytes",
        "tag_count",
      ]),
      approximateSizeBytes: decodeInteger(
        json["approximate_size_bytes"],
        path,
        "approximate_size_bytes"
      ),
      byteUsagePending: decodeBoolean(
        json["byte_usage_pending"],
        path,
        "byte_usage_pending"
      ),
      effectiveQuotaBytes:
        json["effective_quota_bytes"] != null
          ? decodeInteger(json["effective_quota_bytes"], path, "effective_quota_bytes")
          : json["effective_quota_bytes"],
      projects: decodeList(
        json["projects"],
        path,
        "projects",
        (item: any, p: string, i: number) =>
          RegistryProjectUsageResponseSerializer.parse(item, decodePath(p, i))
      ),
      quotaLimitGb:
        json["quota_limit_gb"] != null
          ? decodeInteger(json["quota_limit_gb"], path, "quota_limit_gb")
          : json["quota_limit_gb"],
      quotaReached:
        json["quota_reached"] != null
          ? decodeBoolean(json["quota_reached"], path, "quota_reached")
          : undefined,
      repositoryCount: decodeInteger(json["repository_count"], path, "repository_count"),
      storageUsedBytes:
        json["storage_used_bytes"] != null
          ? decodeInteger(json["storage_used_bytes"], path, "storage_used_bytes")
          : json["storage_used_bytes"],
      tagCount: decodeInteger(json["tag_count"], path, "tag_count"),
    };
  },

  serialize(value: RegistryUsageResponse): any {
    return {
      ...extraProperties(value, [
        "approximateSizeBytes",
        "byteUsagePending",
        "effectiveQuotaBytes",
        "projects",
        "quotaLimitGb",
        "quotaReached",
        "repositoryCount",
        "storageUsedBytes",
        "tagCount",
      ]),
      approximate_size_bytes: value.approximateSizeBytes,
      byte_usage_pending: value.byteUsagePending,
      effective_quota_bytes: value.effectiveQuotaBytes,
      projects: value.projects.map((item: any) =>
        RegistryProjectUsageResponseSerializer.serialize(item)
      ),
      quota_limit_gb: value.quotaLimitGb,
      quota_reached: value.quotaReached,
      repository_count: value.repositoryCount,
      storage_used_bytes: value.storageUsedBytes,
      tag_count: value.tagCount,
    };
  },
};
