// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface UpsertOptimizeConfigRequest {
  /** Collect table statistics with `ANALYZE` on every run. Off by default. */
  analyzeStatisticsEnabled?: boolean | undefined;
  compactFilesEnabled?: boolean | undefined;
  compactFilesSizeThreshold?: string | null | undefined;
  excludePatterns?: string[] | undefined;
  expireSnapshotsEnabled?: boolean | undefined;
  expireSnapshotsRetention?: string | null | undefined;
  includePatterns?: string[] | undefined;
  maxDurationMinutes?: number | null | undefined;
  maxParallelTables?: number | undefined;
  removeOrphanFilesEnabled?: boolean | undefined;
  removeOrphanFilesRetention?: string | null | undefined;
  schedule?: string | undefined;
  skipUnchanged?: boolean | undefined;
  suspend?: boolean | undefined;
}

/** Converts `UpsertOptimizeConfigRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpsertOptimizeConfigRequestSerializer = {
  parse(json: any, path = "$"): UpsertOptimizeConfigRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "analyze_statistics_enabled",
        "compact_files_enabled",
        "compact_files_size_threshold",
        "exclude_patterns",
        "expire_snapshots_enabled",
        "expire_snapshots_retention",
        "include_patterns",
        "max_duration_minutes",
        "max_parallel_tables",
        "remove_orphan_files_enabled",
        "remove_orphan_files_retention",
        "schedule",
        "skip_unchanged",
        "suspend",
      ]),
      analyzeStatisticsEnabled:
        json["analyze_statistics_enabled"] != null
          ? decodeBoolean(
              json["analyze_statistics_enabled"],
              path,
              "analyze_statistics_enabled"
            )
          : undefined,
      compactFilesEnabled:
        json["compact_files_enabled"] != null
          ? decodeBoolean(json["compact_files_enabled"], path, "compact_files_enabled")
          : undefined,
      compactFilesSizeThreshold:
        json["compact_files_size_threshold"] != null
          ? decodeString(
              json["compact_files_size_threshold"],
              path,
              "compact_files_size_threshold"
            )
          : json["compact_files_size_threshold"],
      excludePatterns:
        json["exclude_patterns"] != null
          ? decodeList(
              json["exclude_patterns"],
              path,
              "exclude_patterns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      expireSnapshotsEnabled:
        json["expire_snapshots_enabled"] != null
          ? decodeBoolean(
              json["expire_snapshots_enabled"],
              path,
              "expire_snapshots_enabled"
            )
          : undefined,
      expireSnapshotsRetention:
        json["expire_snapshots_retention"] != null
          ? decodeString(
              json["expire_snapshots_retention"],
              path,
              "expire_snapshots_retention"
            )
          : json["expire_snapshots_retention"],
      includePatterns:
        json["include_patterns"] != null
          ? decodeList(
              json["include_patterns"],
              path,
              "include_patterns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      maxParallelTables:
        json["max_parallel_tables"] != null
          ? decodeInteger(json["max_parallel_tables"], path, "max_parallel_tables")
          : undefined,
      removeOrphanFilesEnabled:
        json["remove_orphan_files_enabled"] != null
          ? decodeBoolean(
              json["remove_orphan_files_enabled"],
              path,
              "remove_orphan_files_enabled"
            )
          : undefined,
      removeOrphanFilesRetention:
        json["remove_orphan_files_retention"] != null
          ? decodeString(
              json["remove_orphan_files_retention"],
              path,
              "remove_orphan_files_retention"
            )
          : json["remove_orphan_files_retention"],
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : undefined,
      skipUnchanged:
        json["skip_unchanged"] != null
          ? decodeBoolean(json["skip_unchanged"], path, "skip_unchanged")
          : undefined,
      suspend:
        json["suspend"] != null
          ? decodeBoolean(json["suspend"], path, "suspend")
          : undefined,
    };
  },

  serialize(value: UpsertOptimizeConfigRequest): any {
    return {
      ...extraProperties(value, [
        "analyzeStatisticsEnabled",
        "compactFilesEnabled",
        "compactFilesSizeThreshold",
        "excludePatterns",
        "expireSnapshotsEnabled",
        "expireSnapshotsRetention",
        "includePatterns",
        "maxDurationMinutes",
        "maxParallelTables",
        "removeOrphanFilesEnabled",
        "removeOrphanFilesRetention",
        "schedule",
        "skipUnchanged",
        "suspend",
      ]),
      analyze_statistics_enabled: value.analyzeStatisticsEnabled,
      compact_files_enabled: value.compactFilesEnabled,
      compact_files_size_threshold: value.compactFilesSizeThreshold,
      exclude_patterns: value.excludePatterns,
      expire_snapshots_enabled: value.expireSnapshotsEnabled,
      expire_snapshots_retention: value.expireSnapshotsRetention,
      include_patterns: value.includePatterns,
      max_duration_minutes: value.maxDurationMinutes,
      max_parallel_tables: value.maxParallelTables,
      remove_orphan_files_enabled: value.removeOrphanFilesEnabled,
      remove_orphan_files_retention: value.removeOrphanFilesRetention,
      schedule: value.schedule,
      skip_unchanged: value.skipUnchanged,
      suspend: value.suspend,
    };
  },
};
