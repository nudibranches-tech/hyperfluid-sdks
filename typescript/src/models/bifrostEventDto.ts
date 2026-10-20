// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface BifrostEventDto {
  bytesScanned?: number | null | undefined;
  dataDockId?: string | null | undefined;
  durationMs?: number | null | undefined;
  errorType?: string | null | undefined;
  principalId?: string | null | undefined;
  principalName?: string | null | undefined;
  principalType?: string | null | undefined;
  protocol?: string | null | undefined;
  queryFingerprint?: string | null | undefined;
  queryId?: string | null | undefined;
  rowsReturned?: number | null | undefined;
  status?: string | null | undefined;
  table?: string | null | undefined;
  /** RFC3339 timestamp. */
  ts: string;
}

/** Converts `BifrostEventDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostEventDtoSerializer = {
  parse(json: any, path = "$"): BifrostEventDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "bytes_scanned",
        "data_dock_id",
        "duration_ms",
        "error_type",
        "principal_id",
        "principal_name",
        "principal_type",
        "protocol",
        "query_fingerprint",
        "query_id",
        "rows_returned",
        "status",
        "table",
        "ts",
      ]),
      bytesScanned:
        json["bytes_scanned"] != null
          ? decodeInteger(json["bytes_scanned"], path, "bytes_scanned")
          : json["bytes_scanned"],
      dataDockId:
        json["data_dock_id"] != null
          ? decodeString(json["data_dock_id"], path, "data_dock_id")
          : json["data_dock_id"],
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      errorType:
        json["error_type"] != null
          ? decodeString(json["error_type"], path, "error_type")
          : json["error_type"],
      principalId:
        json["principal_id"] != null
          ? decodeString(json["principal_id"], path, "principal_id")
          : json["principal_id"],
      principalName:
        json["principal_name"] != null
          ? decodeString(json["principal_name"], path, "principal_name")
          : json["principal_name"],
      principalType:
        json["principal_type"] != null
          ? decodeString(json["principal_type"], path, "principal_type")
          : json["principal_type"],
      protocol:
        json["protocol"] != null
          ? decodeString(json["protocol"], path, "protocol")
          : json["protocol"],
      queryFingerprint:
        json["query_fingerprint"] != null
          ? decodeString(json["query_fingerprint"], path, "query_fingerprint")
          : json["query_fingerprint"],
      queryId:
        json["query_id"] != null
          ? decodeString(json["query_id"], path, "query_id")
          : json["query_id"],
      rowsReturned:
        json["rows_returned"] != null
          ? decodeInteger(json["rows_returned"], path, "rows_returned")
          : json["rows_returned"],
      status:
        json["status"] != null
          ? decodeString(json["status"], path, "status")
          : json["status"],
      table:
        json["table"] != null
          ? decodeString(json["table"], path, "table")
          : json["table"],
      ts: decodeString(json["ts"], path, "ts"),
    };
  },

  serialize(value: BifrostEventDto): any {
    return {
      ...extraProperties(value, [
        "bytesScanned",
        "dataDockId",
        "durationMs",
        "errorType",
        "principalId",
        "principalName",
        "principalType",
        "protocol",
        "queryFingerprint",
        "queryId",
        "rowsReturned",
        "status",
        "table",
        "ts",
      ]),
      bytes_scanned: value.bytesScanned,
      data_dock_id: value.dataDockId,
      duration_ms: value.durationMs,
      error_type: value.errorType,
      principal_id: value.principalId,
      principal_name: value.principalName,
      principal_type: value.principalType,
      protocol: value.protocol,
      query_fingerprint: value.queryFingerprint,
      query_id: value.queryId,
      rows_returned: value.rowsReturned,
      status: value.status,
      table: value.table,
      ts: value.ts,
    };
  },
};
