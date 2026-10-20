// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Per-project usage rollup within the registry (counts + best-effort size). */
export interface RegistryProjectUsageResponse {
  /**
   * Best-effort sum of manifest sizes (`config + layers`) across this
   * project's tags, in bytes. **Approximate** — see
   * [`byte_usage_pending`](RegistryUsageResponse::byte_usage_pending).
   */
  approximateSizeBytes: number;
  /** The `<project-name>` segment. */
  project: string;
  /** Number of repositories under this project (the caller can pull from). */
  repositoryCount: number;
  /** Total number of tags across this project's repositories. */
  tagCount: number;
}

/** Converts `RegistryProjectUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegistryProjectUsageResponseSerializer = {
  parse(json: any, path = "$"): RegistryProjectUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approximate_size_bytes",
        "project",
        "repository_count",
        "tag_count",
      ]),
      approximateSizeBytes: decodeInteger(
        json["approximate_size_bytes"],
        path,
        "approximate_size_bytes"
      ),
      project: decodeString(json["project"], path, "project"),
      repositoryCount: decodeInteger(json["repository_count"], path, "repository_count"),
      tagCount: decodeInteger(json["tag_count"], path, "tag_count"),
    };
  },

  serialize(value: RegistryProjectUsageResponse): any {
    return {
      ...extraProperties(value, [
        "approximateSizeBytes",
        "project",
        "repositoryCount",
        "tagCount",
      ]),
      approximate_size_bytes: value.approximateSizeBytes,
      project: value.project,
      repository_count: value.repositoryCount,
      tag_count: value.tagCount,
    };
  },
};
