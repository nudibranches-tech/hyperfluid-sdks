// this file is @generated
import { extraProperties } from "../json.js";
import {
  type HistogramBucketDto,
  HistogramBucketDtoSerializer,
} from "./histogramBucketDto.js";
import { type LogEntryDto, LogEntryDtoSerializer } from "./logEntryDto.js";
import { type LogSourceDto, LogSourceDtoSerializer } from "./logSourceDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";

export interface ResourceLogsResponse {
  end: number;
  /** Log entries, newest first. */
  entries: LogEntryDto[];
  /**
   * Volume-over-time histogram buckets, ascending by time — for the bar
   * chart above the entries. Reflects the active search/level/pod/container
   * filters and the query window. Best-effort: empty when the facet query
   * returned nothing or failed.
   */
  histogram: HistogramBucketDto[];
  /** Effective (clamped) entry cap applied to this query. */
  limit: number;
  range: MetricsRange;
  resourceId: string;
  resourceType: string;
  /**
   * Distinct (pod, container) sources present in scope, most active first —
   * for the UI source filter. Best-effort: empty when the facet query
   * returned nothing or failed.
   */
  sources: LogSourceDto[];
  start: number;
  /**
   * True when the backend returned `limit` entries — older matching
   * entries likely exist beyond the cap.
   */
  truncated: boolean;
}

/** Converts `ResourceLogsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ResourceLogsResponseSerializer = {
  parse(json: any): ResourceLogsResponse {
    return {
      ...extraProperties(json, [
        "end",
        "entries",
        "histogram",
        "limit",
        "range",
        "resource_id",
        "resource_type",
        "sources",
        "start",
        "truncated",
      ]),
      end: json["end"],
      entries: json["entries"].map((item: any) => LogEntryDtoSerializer.parse(item)),
      histogram: json["histogram"].map((item: any) =>
        HistogramBucketDtoSerializer.parse(item)
      ),
      limit: json["limit"],
      range: MetricsRangeSerializer.parse(json["range"]),
      resourceId: json["resource_id"],
      resourceType: json["resource_type"],
      sources: json["sources"].map((item: any) => LogSourceDtoSerializer.parse(item)),
      start: json["start"],
      truncated: json["truncated"],
    };
  },

  serialize(value: ResourceLogsResponse): any {
    return {
      ...extraProperties(value, [
        "end",
        "entries",
        "histogram",
        "limit",
        "range",
        "resourceId",
        "resourceType",
        "sources",
        "start",
        "truncated",
      ]),
      end: value.end,
      entries: value.entries.map((item: any) => LogEntryDtoSerializer.serialize(item)),
      histogram: value.histogram.map((item: any) =>
        HistogramBucketDtoSerializer.serialize(item)
      ),
      limit: value.limit,
      range: MetricsRangeSerializer.serialize(value.range),
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      sources: value.sources.map((item: any) => LogSourceDtoSerializer.serialize(item)),
      start: value.start,
      truncated: value.truncated,
    };
  },
};
