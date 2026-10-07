// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type TableHealthFinding,
  TableHealthFindingSerializer,
} from "./tableHealthFinding.js";
import {
  type TableHealthSeverity,
  TableHealthSeveritySerializer,
} from "./tableHealthSeverity.js";
/**
 * One table, measured and graded.
 *
 * The raw measurement travels with the verdict on purpose: a badge nobody can
 * check is a badge nobody believes, and the numbers are what make "compact
 * this" an argument rather than an instruction.
 */
export interface IcebergTableHealth {
  /** Mean data file size — the number the compaction target is set against. */
  avgDataFileBytes?: number | null | undefined;
  /**
   * Roughly how few data files compaction could leave behind. A floor, not
   * a promise: Iceberg will not merge across partitions.
   */
  compactedFileEstimate?: number | null | undefined;
  dataBytes?: number | null | undefined;
  dataFileCount?: number | null | undefined;
  deleteBytes?: number | null | undefined;
  deleteFileCount?: number | null | undefined;
  fileCount?: number | null | undefined;
  findings: TableHealthFinding[];
  /**
   * Whether the catalog's maintenance schedule would touch this table.
   *
   * A fragmented table its own schedule excludes is the finding nobody goes
   * looking for: the maintenance page says everything succeeded, because
   * everything it was allowed to touch did.
   */
  inMaintenanceScope: boolean;
  lastCommitAt?: Date | null | undefined;
  maxDataFileBytes?: number | null | undefined;
  measuredAt: Date;
  /**
   * `scan` (an on-demand sweep) or `run` (a maintenance run reporting the
   * state it left the table in).
   */
  measuredBy: string;
  minDataFileBytes?: number | null | undefined;
  oldestSnapshotAt?: Date | null | undefined;
  /**
   * True when only the basic `$files` aggregate could be read, so
   * file-content-dependent findings could not be evaluated at all. The
   * severity then covers less than it appears to, and the UI says so.
   */
  partialMeasurement: boolean;
  recordCount?: number | null | undefined;
  schemaName: string;
  severity: TableHealthSeverity;
  /** Bare table name, split out so the UI does not have to parse the FQN. */
  shortName: string;
  smallDataFileCount?: number | null | undefined;
  /** Share of data files below the threshold, `0..1`. */
  smallFileRatio?: number | null | undefined;
  /**
   * The threshold this measurement's small-file count was taken against.
   * Shown so a reader can tell a stale grading from a current one.
   */
  smallFileThresholdBytes?: number | null | undefined;
  snapshotCount?: number | null | undefined;
  /** `catalog.schema.table` — the same string a maintenance run reports. */
  tableName: string;
  totalBytes?: number | null | undefined;
}

/** Converts `IcebergTableHealth` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergTableHealthSerializer = {
  parse(json: any): IcebergTableHealth {
    return {
      ...extraProperties(json, [
        "avg_data_file_bytes",
        "compacted_file_estimate",
        "data_bytes",
        "data_file_count",
        "delete_bytes",
        "delete_file_count",
        "file_count",
        "findings",
        "in_maintenance_scope",
        "last_commit_at",
        "max_data_file_bytes",
        "measured_at",
        "measured_by",
        "min_data_file_bytes",
        "oldest_snapshot_at",
        "partial_measurement",
        "record_count",
        "schema_name",
        "severity",
        "short_name",
        "small_data_file_count",
        "small_file_ratio",
        "small_file_threshold_bytes",
        "snapshot_count",
        "table_name",
        "total_bytes",
      ]),
      avgDataFileBytes: json["avg_data_file_bytes"],
      compactedFileEstimate: json["compacted_file_estimate"],
      dataBytes: json["data_bytes"],
      dataFileCount: json["data_file_count"],
      deleteBytes: json["delete_bytes"],
      deleteFileCount: json["delete_file_count"],
      fileCount: json["file_count"],
      findings: json["findings"].map((item: any) =>
        TableHealthFindingSerializer.parse(item)
      ),
      inMaintenanceScope: json["in_maintenance_scope"],
      lastCommitAt:
        json["last_commit_at"] != null
          ? parseDateTime(json["last_commit_at"])
          : json["last_commit_at"],
      maxDataFileBytes: json["max_data_file_bytes"],
      measuredAt: parseDateTime(json["measured_at"]),
      measuredBy: json["measured_by"],
      minDataFileBytes: json["min_data_file_bytes"],
      oldestSnapshotAt:
        json["oldest_snapshot_at"] != null
          ? parseDateTime(json["oldest_snapshot_at"])
          : json["oldest_snapshot_at"],
      partialMeasurement: json["partial_measurement"],
      recordCount: json["record_count"],
      schemaName: json["schema_name"],
      severity: TableHealthSeveritySerializer.parse(json["severity"]),
      shortName: json["short_name"],
      smallDataFileCount: json["small_data_file_count"],
      smallFileRatio: json["small_file_ratio"],
      smallFileThresholdBytes: json["small_file_threshold_bytes"],
      snapshotCount: json["snapshot_count"],
      tableName: json["table_name"],
      totalBytes: json["total_bytes"],
    };
  },

  serialize(value: IcebergTableHealth): any {
    return {
      ...extraProperties(value, [
        "avgDataFileBytes",
        "compactedFileEstimate",
        "dataBytes",
        "dataFileCount",
        "deleteBytes",
        "deleteFileCount",
        "fileCount",
        "findings",
        "inMaintenanceScope",
        "lastCommitAt",
        "maxDataFileBytes",
        "measuredAt",
        "measuredBy",
        "minDataFileBytes",
        "oldestSnapshotAt",
        "partialMeasurement",
        "recordCount",
        "schemaName",
        "severity",
        "shortName",
        "smallDataFileCount",
        "smallFileRatio",
        "smallFileThresholdBytes",
        "snapshotCount",
        "tableName",
        "totalBytes",
      ]),
      avg_data_file_bytes: value.avgDataFileBytes,
      compacted_file_estimate: value.compactedFileEstimate,
      data_bytes: value.dataBytes,
      data_file_count: value.dataFileCount,
      delete_bytes: value.deleteBytes,
      delete_file_count: value.deleteFileCount,
      file_count: value.fileCount,
      findings: value.findings.map((item: any) =>
        TableHealthFindingSerializer.serialize(item)
      ),
      in_maintenance_scope: value.inMaintenanceScope,
      last_commit_at: value.lastCommitAt,
      max_data_file_bytes: value.maxDataFileBytes,
      measured_at: value.measuredAt,
      measured_by: value.measuredBy,
      min_data_file_bytes: value.minDataFileBytes,
      oldest_snapshot_at: value.oldestSnapshotAt,
      partial_measurement: value.partialMeasurement,
      record_count: value.recordCount,
      schema_name: value.schemaName,
      severity: TableHealthSeveritySerializer.serialize(value.severity),
      short_name: value.shortName,
      small_data_file_count: value.smallDataFileCount,
      small_file_ratio: value.smallFileRatio,
      small_file_threshold_bytes: value.smallFileThresholdBytes,
      snapshot_count: value.snapshotCount,
      table_name: value.tableName,
      total_bytes: value.totalBytes,
    };
  },
};
