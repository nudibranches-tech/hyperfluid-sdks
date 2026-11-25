// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type CollectorState, CollectorStateSerializer } from "./collectorState.js";

export interface CollectorStatus {
  lastSuccessAt?: Date | null | undefined;
  /** Events the relay reported lost in the last pass: the counts are a floor. */
  lostEvents: number;
  /** Edges the last pass could not keep because it reached its bound. */
  refusedEdges: number;
  state: CollectorState | (string & {});
  /**
   * Seconds at the start of the last pass's window that a node's Hubble
   * ring buffer had already overwritten: traffic of those seconds on that
   * node is missing. Any of these three above 0 means the map may be
   * incomplete.
   */
  uncoveredSecs: number;
}

/** Converts `CollectorStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const CollectorStatusSerializer = {
  parse(json: any, path = "$"): CollectorStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "last_success_at",
        "lost_events",
        "refused_edges",
        "state",
        "uncovered_secs",
      ]),
      lastSuccessAt:
        json["last_success_at"] != null
          ? decodeDateTime(json["last_success_at"], path, "last_success_at")
          : json["last_success_at"],
      lostEvents: decodeInteger(json["lost_events"], path, "lost_events"),
      refusedEdges: decodeInteger(json["refused_edges"], path, "refused_edges"),
      state: CollectorStateSerializer.parse(json["state"], decodePath(path, "state")),
      uncoveredSecs: decodeInteger(json["uncovered_secs"], path, "uncovered_secs"),
    };
  },

  serialize(value: CollectorStatus): any {
    return {
      ...extraProperties(value, [
        "lastSuccessAt",
        "lostEvents",
        "refusedEdges",
        "state",
        "uncoveredSecs",
      ]),
      last_success_at: value.lastSuccessAt,
      lost_events: value.lostEvents,
      refused_edges: value.refusedEdges,
      state: CollectorStateSerializer.serialize(value.state),
      uncovered_secs: value.uncoveredSecs,
    };
  },
};
