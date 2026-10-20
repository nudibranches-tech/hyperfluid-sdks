// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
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
  /** Docks left out because their policy engine could not say what the caller may see. */
  unavailableDataDocks?: string[] | undefined;
}

/** Converts `UnifiedCatalogResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const UnifiedCatalogResponseSerializer = {
  parse(json: any, path = "$"): UnifiedCatalogResponse {
    decodeObject(json, path);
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
        "unavailable_data_docks",
      ]),
      byCatalog: decodeMap(
        json["by_catalog"],
        path,
        "by_catalog",
        (entry: any, p: string, key: string) =>
          decodeList(entry, p, key, (item: any, p: string, i: number) =>
            decodeString(item, p, i)
          )
      ),
      byDataDock: decodeMap(
        json["by_data_dock"],
        path,
        "by_data_dock",
        (entry: any, p: string, key: string) =>
          decodeList(entry, p, key, (item: any, p: string, i: number) =>
            decodeString(item, p, i)
          )
      ),
      bySchema: decodeMap(
        json["by_schema"],
        path,
        "by_schema",
        (entry: any, p: string, key: string) =>
          decodeList(entry, p, key, (item: any, p: string, i: number) =>
            decodeString(item, p, i)
          )
      ),
      dataDockCounts: decodeMap(
        json["data_dock_counts"],
        path,
        "data_dock_counts",
        (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
      ),
      lastUpdated: decodeDateTime(json["last_updated"], path, "last_updated"),
      searchIndex: decodeMap(
        json["search_index"],
        path,
        "search_index",
        (entry: any, p: string, key: string) =>
          decodeList(entry, p, key, (item: any, p: string, i: number) =>
            decodeString(item, p, i)
          )
      ),
      tables: decodeMap(
        json["tables"],
        path,
        "tables",
        (entry: any, p: string, key: string) =>
          TableDataProductResponseSerializer.parse(entry, decodePath(p, key))
      ),
      totalCount: decodeInteger(json["total_count"], path, "total_count"),
      unavailableDataDocks:
        json["unavailable_data_docks"] != null
          ? decodeList(
              json["unavailable_data_docks"],
              path,
              "unavailable_data_docks",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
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
        "unavailableDataDocks",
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
      unavailable_data_docks: value.unavailableDataDocks,
    };
  },
};
