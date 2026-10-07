// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): TableDataProductResponse {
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
      catalogName: json["catalog_name"],
      columnCount: json["column_count"],
      columns: json["columns"].map((item: any) =>
        TableColumnResponseSerializer.parse(item)
      ),
      dataDockHost: json["data_dock_host"],
      dataDockId: json["data_dock_id"],
      dataDockName: json["data_dock_name"],
      dataDockPort: json["data_dock_port"],
      dataDockType: json["data_dock_type"],
      id: json["id"],
      lastRefreshed:
        json["last_refreshed"] != null
          ? parseDateTime(json["last_refreshed"])
          : json["last_refreshed"],
      schemaName: json["schema_name"],
      status: json["status"],
      tableName: json["table_name"],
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
