// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PipelineResponseData,
  PipelineResponseDataSerializer,
} from "./pipelineResponseData.js";
import {
  type PipelineTypeCount,
  PipelineTypeCountSerializer,
} from "./pipelineTypeCount.js";
/**
 * Response for `GET /organizations/{organization_id}/pipelines/stats` — every
 * number the pipelines overview page needs, aggregated in SQL rather than
 * derived client-side from a fetched page of rows (which silently undercounts
 * past the list endpoint's page-size ceiling).
 */
export interface PipelinesStats {
  /** Pipelines currently scheduling runs (`suspended = false`). */
  active: number;
  /** Per-type counts, most common type first. */
  byType: PipelineTypeCount[];
  /**
   * The most recently created pipelines, newest first. Capped at 6 to match
   * `RECENT_LIMIT` in the console's `pipelines/overview.tsx`.
   */
  recent: PipelineResponseData[];
  /** Pipelines with no new scheduled runs (`suspended = true`). */
  suspended: number;
  /**
   * Total pipelines matching the request's scope, across every type and
   * suspend state.
   */
  total: number;
}

/** Converts `PipelinesStats` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelinesStatsSerializer = {
  parse(json: any, path = "$"): PipelinesStats {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["active", "by_type", "recent", "suspended", "total"]),
      active: decodeInteger(json["active"], path, "active"),
      byType: decodeList(
        json["by_type"],
        path,
        "by_type",
        (item: any, p: string, i: number) =>
          PipelineTypeCountSerializer.parse(item, decodePath(p, i))
      ),
      recent: decodeList(
        json["recent"],
        path,
        "recent",
        (item: any, p: string, i: number) =>
          PipelineResponseDataSerializer.parse(item, decodePath(p, i))
      ),
      suspended: decodeInteger(json["suspended"], path, "suspended"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: PipelinesStats): any {
    return {
      ...extraProperties(value, ["active", "byType", "recent", "suspended", "total"]),
      active: value.active,
      by_type: value.byType.map((item: any) =>
        PipelineTypeCountSerializer.serialize(item)
      ),
      recent: value.recent.map((item: any) =>
        PipelineResponseDataSerializer.serialize(item)
      ),
      suspended: value.suspended,
      total: value.total,
    };
  },
};
