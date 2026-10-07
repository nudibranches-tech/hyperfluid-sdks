// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type TableDataProductResponse,
  TableDataProductResponseSerializer,
} from "./tableDataProductResponse.js";

export interface UnifiedCatalogResponse {
  byCatalog: { [key: string]: string[] };
  byDataDock: { [key: string]: string[] };
  bySchema: { [key: string]: string[] };
  dataDockCounts: { [key: string]: number };
  lastUpdated: Date;
  searchIndex: { [key: string]: string[] };
  tables: { [key: string]: TableDataProductResponse };
  totalCount: number;
}

/** Converts `UnifiedCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const UnifiedCatalogResponseSerializer = {
  parse(json: any): UnifiedCatalogResponse {
    return {
      ...extraProperties(json, [
        "by_catalog",
        "by_data_dock",
        "by_schema",
        "data_dock_counts",
        "last_updated",
        "search_index",
        "tables",
        "total_count",
      ]),
      byCatalog: json["by_catalog"],
      byDataDock: json["by_data_dock"],
      bySchema: json["by_schema"],
      dataDockCounts: json["data_dock_counts"],
      lastUpdated: parseDateTime(json["last_updated"]),
      searchIndex: json["search_index"],
      tables: Object.fromEntries(
        Object.entries(json["tables"]).map(([key, entry]: [string, any]) => [
          key,
          TableDataProductResponseSerializer.parse(entry),
        ])
      ),
      totalCount: json["total_count"],
    };
  },

  serialize(value: UnifiedCatalogResponse): any {
    return {
      ...extraProperties(value, [
        "byCatalog",
        "byDataDock",
        "bySchema",
        "dataDockCounts",
        "lastUpdated",
        "searchIndex",
        "tables",
        "totalCount",
      ]),
      by_catalog: value.byCatalog,
      by_data_dock: value.byDataDock,
      by_schema: value.bySchema,
      data_dock_counts: value.dataDockCounts,
      last_updated: value.lastUpdated,
      search_index: value.searchIndex,
      tables: Object.fromEntries(
        Object.entries(value.tables).map(([key, entry]) => [
          key,
          TableDataProductResponseSerializer.serialize(entry),
        ])
      ),
      total_count: value.totalCount,
    };
  },
};
