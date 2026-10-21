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
/**
 * The per-harbor registry usage / quota read model (ADR-0014 #2303).
 *
 * Returns the **exact per-harbor quota limit** (from the Registry CR
 * `spec.storage_quota_gb`; `null` ⇒ inherits the org `OrgStorage` quota), plus
 * repository / tag **counts** and a **best-effort** size sum derived from the
 * manifests the caller can pull. **Byte-level per-project usage accounting is
 * DEFERRED to #2300** (push-time blob accounting in the broker); until then
 * `byte_usage_pending = true` flags every size field as approximate and not
 * authoritative — the UI (#2307) must label it as such.
 */
export interface RegistryUsageResponse {
  /**
   * Best-effort total size in bytes (`Σ config + layers` over visible tags).
   * **Approximate** — see `byte_usage_pending`.
   */
  approximateSizeBytes: number;
  /**
   * `true` in v1: byte-level usage is best-effort (summed from manifests the
   * caller can see, blobs double-counted across projects à la Harbor) and
   * **authoritative per-project byte accounting is pending #2300**. The UI
   * must surface size as approximate while this is `true`.
   */
  byteUsagePending: boolean;
  /** Per-project rollup. */
  projects: RegistryProjectUsageResponse[];
  /**
   * Per-org storage quota in GB (exact, via the Ceph tenant `max_size`).
   * `null` means the registry inherits the org's `OrgStorage` quota (the
   * effective limit is resolved by the operator and not on the CR spec).
   */
  quotaLimitGb?: number | null | undefined;
  /** Total repositories the caller can see (all projects, gated by org role). */
  repositoryCount: number;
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
        "projects",
        "quota_limit_gb",
        "repository_count",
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
      repositoryCount: decodeInteger(json["repository_count"], path, "repository_count"),
      tagCount: decodeInteger(json["tag_count"], path, "tag_count"),
    };
  },

  serialize(value: RegistryUsageResponse): any {
    return {
      ...extraProperties(value, [
        "approximateSizeBytes",
        "byteUsagePending",
        "projects",
        "quotaLimitGb",
        "repositoryCount",
        "tagCount",
      ]),
      approximate_size_bytes: value.approximateSizeBytes,
      byte_usage_pending: value.byteUsagePending,
      projects: value.projects.map((item: any) =>
        RegistryProjectUsageResponseSerializer.serialize(item)
      ),
      quota_limit_gb: value.quotaLimitGb,
      repository_count: value.repositoryCount,
      tag_count: value.tagCount,
    };
  },
};
