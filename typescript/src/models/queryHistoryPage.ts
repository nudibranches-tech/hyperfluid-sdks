// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): QueryHistoryPage {
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: json["data"].map((item: any) => QueryHistoryEntrySerializer.parse(item)),
      limit: json["limit"],
      page: json["page"],
      total: json["total"],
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
