// this file is @generated
import { extraProperties } from "../json.js";
import { type SavedQuery, SavedQuerySerializer } from "./savedQuery.js";
/**
 * One page of `GET /api/v1/tiny-query/queries`.
 *
 * Shape mirrors `PipelinesPage` (`data`/`total`/`page`/`limit`) — same
 * pagination contract, different resource.
 */
export interface SavedQueriesPage {
  data: SavedQuery[];
  /** Page size actually served. */
  limit: number;
  /** Zero-based page index actually served. */
  page: number;
  /**
   * Total rows matching the filters, ignoring `page`/`limit` — for the
   * caller to compute page count.
   */
  total: number;
}

/** Converts `SavedQueriesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const SavedQueriesPageSerializer = {
  parse(json: any): SavedQueriesPage {
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: json["data"].map((item: any) => SavedQuerySerializer.parse(item)),
      limit: json["limit"],
      page: json["page"],
      total: json["total"],
    };
  },

  serialize(value: SavedQueriesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) => SavedQuerySerializer.serialize(item)),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
