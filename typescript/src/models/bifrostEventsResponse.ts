// this file is @generated
import { extraProperties } from "../json.js";
import { type BifrostEventDto, BifrostEventDtoSerializer } from "./bifrostEventDto.js";
import { type MetricsRange, MetricsRangeSerializer } from "./metricsRange.js";

export interface BifrostEventsResponse {
  end: number;
  events: BifrostEventDto[];
  /** Opaque cursor for the next page; `None` when this was the last page. */
  nextCursor?: string | null | undefined;
  range: MetricsRange;
  start: number;
}

/** Converts `BifrostEventsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const BifrostEventsResponseSerializer = {
  parse(json: any): BifrostEventsResponse {
    return {
      ...extraProperties(json, ["end", "events", "next_cursor", "range", "start"]),
      end: json["end"],
      events: json["events"].map((item: any) => BifrostEventDtoSerializer.parse(item)),
      nextCursor: json["next_cursor"],
      range: MetricsRangeSerializer.parse(json["range"]),
      start: json["start"],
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
