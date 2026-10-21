// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface IcebergOptimizeConfig {
  analyzeStatisticsEnabled: boolean;
  compactFilesEnabled: boolean;
  compactFilesSizeThreshold?: string | null | undefined;
  createdAt: Date;
  dataContainerId: string;
  /** Glob patterns excluded after `include_patterns` has been applied. */
  excludePatterns: string[];
  expireSnapshotsEnabled: boolean;
  expireSnapshotsRetention?: string | null | undefined;
  id: string;
  /** Glob patterns matched against `schema.table`. Empty means every table. */
  includePatterns: string[];
  lastRunAt?: Date | null | undefined;
  lastRunStatus?: string | null | undefined;
  /**
   * Wall-clock budget for a run. `None` means unbounded, which is also what
   * every pre-existing config has.
   */
  maxDurationMinutes?: number | null | undefined;
  /** How many tables the runner may optimize concurrently. */
  maxParallelTables: number;
  removeOrphanFilesEnabled: boolean;
  removeOrphanFilesRetention?: string | null | undefined;
  schedule: string;
  /**
   * Skip a table whose current snapshot is the one a previous run already
   * left it optimized at.
   */
  skipUnchanged: boolean;
  suspend: boolean;
  tablesOptimized?: number | null | undefined;
  updatedAt: Date;
}

/** Converts `IcebergOptimizeConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergOptimizeConfigSerializer = {
  parse(json: any, path = "$"): IcebergOptimizeConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "analyze_statistics_enabled",
        "compact_files_enabled",
        "compact_files_size_threshold",
        "created_at",
        "data_container_id",
        "exclude_patterns",
        "expire_snapshots_enabled",
        "expire_snapshots_retention",
        "id",
        "include_patterns",
        "last_run_at",
        "last_run_status",
        "max_duration_minutes",
        "max_parallel_tables",
        "remove_orphan_files_enabled",
        "remove_orphan_files_retention",
        "schedule",
        "skip_unchanged",
        "suspend",
        "tables_optimized",
        "updated_at",
      ]),
      analyzeStatisticsEnabled: decodeBoolean(
        json["analyze_statistics_enabled"],
        path,
        "analyze_statistics_enabled"
      ),
      compactFilesEnabled: decodeBoolean(
        json["compact_files_enabled"],
        path,
        "compact_files_enabled"
      ),
      compactFilesSizeThreshold:
        json["compact_files_size_threshold"] != null
          ? decodeString(
              json["compact_files_size_threshold"],
              path,
              "compact_files_size_threshold"
            )
          : json["compact_files_size_threshold"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      excludePatterns: decodeList(
        json["exclude_patterns"],
        path,
        "exclude_patterns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      expireSnapshotsEnabled: decodeBoolean(
        json["expire_snapshots_enabled"],
        path,
        "expire_snapshots_enabled"
      ),
      expireSnapshotsRetention:
        json["expire_snapshots_retention"] != null
          ? decodeString(
              json["expire_snapshots_retention"],
              path,
              "expire_snapshots_retention"
            )
          : json["expire_snapshots_retention"],
      id: decodeString(json["id"], path, "id"),
      includePatterns: decodeList(
        json["include_patterns"],
        path,
        "include_patterns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      lastRunAt:
        json["last_run_at"] != null
          ? decodeDateTime(json["last_run_at"], path, "last_run_at")
          : json["last_run_at"],
      lastRunStatus:
        json["last_run_status"] != null
          ? decodeString(json["last_run_status"], path, "last_run_status")
          : json["last_run_status"],
      maxDurationMinutes:
        json["max_duration_minutes"] != null
          ? decodeInteger(json["max_duration_minutes"], path, "max_duration_minutes")
          : json["max_duration_minutes"],
      maxParallelTables: decodeInteger(
        json["max_parallel_tables"],
        path,
        "max_parallel_tables"
      ),
      removeOrphanFilesEnabled: decodeBoolean(
        json["remove_orphan_files_enabled"],
        path,
        "remove_orphan_files_enabled"
      ),
      removeOrphanFilesRetention:
        json["remove_orphan_files_retention"] != null
          ? decodeString(
              json["remove_orphan_files_retention"],
              path,
              "remove_orphan_files_retention"
            )
          : json["remove_orphan_files_retention"],
      schedule: decodeString(json["schedule"], path, "schedule"),
      skipUnchanged: decodeBoolean(json["skip_unchanged"], path, "skip_unchanged"),
      suspend: decodeBoolean(json["suspend"], path, "suspend"),
      tablesOptimized:
        json["tables_optimized"] != null
          ? decodeInteger(json["tables_optimized"], path, "tables_optimized")
          : json["tables_optimized"],
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: IcebergOptimizeConfig): any {
    return {
      ...extraProperties(value, [
        "analyzeStatisticsEnabled",
        "compactFilesEnabled",
        "compactFilesSizeThreshold",
        "createdAt",
        "dataContainerId",
        "excludePatterns",
        "expireSnapshotsEnabled",
        "expireSnapshotsRetention",
        "id",
        "includePatterns",
        "lastRunAt",
        "lastRunStatus",
        "maxDurationMinutes",
        "maxParallelTables",
        "removeOrphanFilesEnabled",
        "removeOrphanFilesRetention",
        "schedule",
        "skipUnchanged",
        "suspend",
        "tablesOptimized",
        "updatedAt",
      ]),
      analyze_statistics_enabled: value.analyzeStatisticsEnabled,
      compact_files_enabled: value.compactFilesEnabled,
      compact_files_size_threshold: value.compactFilesSizeThreshold,
      created_at: value.createdAt,
      data_container_id: value.dataContainerId,
      exclude_patterns: value.excludePatterns,
      expire_snapshots_enabled: value.expireSnapshotsEnabled,
      expire_snapshots_retention: value.expireSnapshotsRetention,
      id: value.id,
      include_patterns: value.includePatterns,
      last_run_at: value.lastRunAt,
      last_run_status: value.lastRunStatus,
      max_duration_minutes: value.maxDurationMinutes,
      max_parallel_tables: value.maxParallelTables,
      remove_orphan_files_enabled: value.removeOrphanFilesEnabled,
      remove_orphan_files_retention: value.removeOrphanFilesRetention,
      schedule: value.schedule,
      skip_unchanged: value.skipUnchanged,
      suspend: value.suspend,
      tables_optimized: value.tablesOptimized,
      updated_at: value.updatedAt,
    };
  },
};
