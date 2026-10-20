// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type TableColumnResponse,
  TableColumnResponseSerializer,
} from "./tableColumnResponse.js";

export interface TableDataProductResponse {
  catalogName: string;
  columnCount: number;
  columns: TableColumnResponse[];
  dataDockHost: string;
  dataDockId: string;
  dataDockName: string;
  dataDockPort: number;
  dataDockType: string;
  id: string;
  lastRefreshed?: Date | null | undefined;
  schemaName: string;
  status: string;
  tableName: string;
}

/** Converts `TableDataProductResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TableDataProductResponseSerializer = {
  parse(json: any, path = "$"): TableDataProductResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "catalog_name",
        "column_count",
        "columns",
        "data_dock_host",
        "data_dock_id",
        "data_dock_name",
        "data_dock_port",
        "data_dock_type",
        "id",
        "last_refreshed",
        "schema_name",
        "status",
        "table_name",
      ]),
      catalogName: decodeString(json["catalog_name"], path, "catalog_name"),
      columnCount: decodeInteger(json["column_count"], path, "column_count"),
      columns: decodeList(
        json["columns"],
        path,
        "columns",
        (item: any, p: string, i: number) =>
          TableColumnResponseSerializer.parse(item, decodePath(p, i))
      ),
      dataDockHost: decodeString(json["data_dock_host"], path, "data_dock_host"),
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      dataDockName: decodeString(json["data_dock_name"], path, "data_dock_name"),
      dataDockPort: decodeInteger(json["data_dock_port"], path, "data_dock_port"),
      dataDockType: decodeString(json["data_dock_type"], path, "data_dock_type"),
      id: decodeString(json["id"], path, "id"),
      lastRefreshed:
        json["last_refreshed"] != null
          ? decodeDateTime(json["last_refreshed"], path, "last_refreshed")
          : json["last_refreshed"],
      schemaName: decodeString(json["schema_name"], path, "schema_name"),
      status: decodeString(json["status"], path, "status"),
      tableName: decodeString(json["table_name"], path, "table_name"),
    };
  },

  serialize(value: TableDataProductResponse): any {
    return {
      ...extraProperties(value, [
        "catalogName",
        "columnCount",
        "columns",
        "dataDockHost",
        "dataDockId",
        "dataDockName",
        "dataDockPort",
        "dataDockType",
        "id",
        "lastRefreshed",
        "schemaName",
        "status",
        "tableName",
      ]),
      catalog_name: value.catalogName,
      column_count: value.columnCount,
      columns: value.columns.map((item: any) =>
        TableColumnResponseSerializer.serialize(item)
      ),
      data_dock_host: value.dataDockHost,
      data_dock_id: value.dataDockId,
      data_dock_name: value.dataDockName,
      data_dock_port: value.dataDockPort,
      data_dock_type: value.dataDockType,
      id: value.id,
      last_refreshed: value.lastRefreshed,
      schema_name: value.schemaName,
      status: value.status,
      table_name: value.tableName,
    };
  },
};
