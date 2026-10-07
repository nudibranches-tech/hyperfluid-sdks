// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Aggregate run counts on a `NextflowResponse` - always from the same
 * `LEFT JOIN`/subquery the row itself came from, never a follow-up query.
 */
export interface NextflowRunCountsResponse {
  /** Runs in `Pending` or `Running`. */
  active: number;
  total: number;
}

/** Converts `NextflowRunCountsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const NextflowRunCountsResponseSerializer = {
  parse(json: any): NextflowRunCountsResponse {
    return {
      ...extraProperties(json, ["active", "total"]),
      active: json["active"],
      total: json["total"],
    };
  },

  serialize(value: NextflowRunCountsResponse): any {
    return {
      ...extraProperties(value, ["active", "total"]),
      active: value.active,
      total: value.total,
    };
  },
};
