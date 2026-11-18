// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type HistogramBucketDto,
  HistogramBucketDtoSerializer,
} from "./histogramBucketDto.js";
import { type LogEntryDto, LogEntryDtoSerializer } from "./logEntryDto.js";
import { type LogSourceDto, LogSourceDtoSerializer } from "./logSourceDto.js";
import { type LogsPartsDto, LogsPartsDtoSerializer } from "./logsPartsDto.js";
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
  parts?: LogsPartsDto | null | undefined;
  range: MetricsRange | (string & {});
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
  parse(json: any, path = "$"): ResourceLogsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "end",
        "entries",
        "histogram",
        "limit",
        "parts",
        "range",
        "resource_id",
        "resource_type",
        "sources",
        "start",
        "truncated",
      ]),
      end: decodeInteger(json["end"], path, "end"),
      entries: decodeList(
        json["entries"],
        path,
        "entries",
        (item: any, p: string, i: number) =>
          LogEntryDtoSerializer.parse(item, decodePath(p, i))
      ),
      histogram: decodeList(
        json["histogram"],
        path,
        "histogram",
        (item: any, p: string, i: number) =>
          HistogramBucketDtoSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      parts:
        json["parts"] != null
          ? LogsPartsDtoSerializer.parse(json["parts"], decodePath(path, "parts"))
          : json["parts"],
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      resourceType: decodeString(json["resource_type"], path, "resource_type"),
      sources: decodeList(
        json["sources"],
        path,
        "sources",
        (item: any, p: string, i: number) =>
          LogSourceDtoSerializer.parse(item, decodePath(p, i))
      ),
      start: decodeInteger(json["start"], path, "start"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: ResourceLogsResponse): any {
    return {
      ...extraProperties(value, [
        "end",
        "entries",
        "histogram",
        "limit",
        "parts",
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
      parts:
        value.parts != null ? LogsPartsDtoSerializer.serialize(value.parts) : value.parts,
      range: MetricsRangeSerializer.serialize(value.range),
      resource_id: value.resourceId,
      resource_type: value.resourceType,
      sources: value.sources.map((item: any) => LogSourceDtoSerializer.serialize(item)),
      start: value.start,
      truncated: value.truncated,
    };
  },
};
