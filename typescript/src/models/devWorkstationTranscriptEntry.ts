// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * One entry of a transcript. The event is the typed payload, so the console
 * renders an agent request and a terminal command differently without the
 * server flattening them into strings first.
 */
export interface DevWorkstationTranscriptEntry {
  /** Keycloak subject of the person who did this. */
  actor: string;
  event: { [key: string]: unknown };
  id: string;
  recordedAt: Date;
}

/** Converts `DevWorkstationTranscriptEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationTranscriptEntrySerializer = {
  parse(json: any, path = "$"): DevWorkstationTranscriptEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["actor", "event", "id", "recorded_at"]),
      actor: decodeString(json["actor"], path, "actor"),
      event: decodeMap(json["event"], path, "event", (entry: any) => entry),
      id: decodeString(json["id"], path, "id"),
      recordedAt: decodeDateTime(json["recorded_at"], path, "recorded_at"),
    };
  },

  serialize(value: DevWorkstationTranscriptEntry): any {
    return {
      ...extraProperties(value, ["actor", "event", "id", "recordedAt"]),
      actor: value.actor,
      event: value.event,
      id: value.id,
      recorded_at: value.recordedAt,
    };
  },
};
