// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One sweep of a catalog. */
export interface IcebergHealthScan {
  completedAt?: Date | null | undefined;
  dataContainerId: string;
  error?: string | null | undefined;
  id: string;
  startedAt: Date;
  /** `running`, `Success`, `PartialFailure`, `Failed` or `Aborted`. */
  status: string;
  tablesFailed: number;
  tablesScanned: number;
  /** `None` until the sweep has finished listing the catalog. */
  tablesTotal?: number | null | undefined;
  triggeredBy?: string | null | undefined;
}

/** Converts `IcebergHealthScan` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergHealthScanSerializer = {
  parse(json: any, path = "$"): IcebergHealthScan {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "completed_at",
        "data_container_id",
        "error",
        "id",
        "started_at",
        "status",
        "tables_failed",
        "tables_scanned",
        "tables_total",
        "triggered_by",
      ]),
      completedAt:
        json["completed_at"] != null
          ? decodeDateTime(json["completed_at"], path, "completed_at")
          : json["completed_at"],
      dataContainerId: decodeString(json["data_container_id"], path, "data_container_id"),
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      id: decodeString(json["id"], path, "id"),
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
      status: decodeString(json["status"], path, "status"),
      tablesFailed: decodeInteger(json["tables_failed"], path, "tables_failed"),
      tablesScanned: decodeInteger(json["tables_scanned"], path, "tables_scanned"),
      tablesTotal:
        json["tables_total"] != null
          ? decodeInteger(json["tables_total"], path, "tables_total")
          : json["tables_total"],
      triggeredBy:
        json["triggered_by"] != null
          ? decodeString(json["triggered_by"], path, "triggered_by")
          : json["triggered_by"],
    };
  },

  serialize(value: IcebergHealthScan): any {
    return {
      ...extraProperties(value, [
        "completedAt",
        "dataContainerId",
        "error",
        "id",
        "startedAt",
        "status",
        "tablesFailed",
        "tablesScanned",
        "tablesTotal",
        "triggeredBy",
      ]),
      completed_at: value.completedAt,
      data_container_id: value.dataContainerId,
      error: value.error,
      id: value.id,
      started_at: value.startedAt,
      status: value.status,
      tables_failed: value.tablesFailed,
      tables_scanned: value.tablesScanned,
      tables_total: value.tablesTotal,
      triggered_by: value.triggeredBy,
    };
  },
};
