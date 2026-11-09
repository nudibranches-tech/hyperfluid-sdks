// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BifrostEventDto, BifrostEventDtoSerializer } from "./bifrostEventDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";

export interface BifrostEventsResponse {
  end: number;
  events: BifrostEventDto[];
  /** Opaque cursor for the next page; `None` when this was the last page. */
  nextCursor?: string | null | undefined;
  range: MetricsRange | (string & {});
  start: number;
}

/** Converts `BifrostEventsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostEventsResponseSerializer = {
  parse(json: any, path = "$"): BifrostEventsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end", "events", "next_cursor", "range", "start"]),
      end: decodeInteger(json["end"], path, "end"),
      events: decodeList(
        json["events"],
        path,
        "events",
        (item: any, p: string, i: number) =>
          BifrostEventDtoSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
      range: MetricsRangeSerializer.parse(json["range"], decodePath(path, "range")),
      start: decodeInteger(json["start"], path, "start"),
    };
  },

  serialize(value: BifrostEventsResponse): any {
    return {
      ...extraProperties(value, ["end", "events", "nextCursor", "range", "start"]),
      end: value.end,
      events: value.events.map((item: any) => BifrostEventDtoSerializer.serialize(item)),
      next_cursor: value.nextCursor,
      range: MetricsRangeSerializer.serialize(value.range),
      start: value.start,
    };
  },
};
