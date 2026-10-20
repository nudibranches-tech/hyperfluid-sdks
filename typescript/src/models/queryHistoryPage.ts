// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type QueryHistoryEntry,
  QueryHistoryEntrySerializer,
} from "./queryHistoryEntry.js";
/**
 * One page of `GET /api/v1/tiny-query/history`. Shape mirrors
 * `SavedQueriesPage`/`PipelinesPage`.
 */
export interface QueryHistoryPage {
  data: QueryHistoryEntry[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `QueryHistoryPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const QueryHistoryPageSerializer = {
  parse(json: any, path = "$"): QueryHistoryPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        QueryHistoryEntrySerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: QueryHistoryPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) => QueryHistoryEntrySerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
