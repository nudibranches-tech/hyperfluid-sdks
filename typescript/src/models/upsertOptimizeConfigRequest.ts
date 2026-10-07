// this file is @generated
import { extraProperties } from "../json.js";

export interface UpsertOptimizeConfigRequest {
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
  parse(json: any): UpsertOptimizeConfigRequest {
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
      analyzeStatisticsEnabled: json["analyze_statistics_enabled"],
      compactFilesEnabled: json["compact_files_enabled"],
      compactFilesSizeThreshold: json["compact_files_size_threshold"],
      excludePatterns: json["exclude_patterns"],
      expireSnapshotsEnabled: json["expire_snapshots_enabled"],
      expireSnapshotsRetention: json["expire_snapshots_retention"],
      includePatterns: json["include_patterns"],
      maxDurationMinutes: json["max_duration_minutes"],
      maxParallelTables: json["max_parallel_tables"],
      removeOrphanFilesEnabled: json["remove_orphan_files_enabled"],
      removeOrphanFilesRetention: json["remove_orphan_files_retention"],
      schedule: json["schedule"],
      skipUnchanged: json["skip_unchanged"],
      suspend: json["suspend"],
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
