// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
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
  parse(json: any): DevWorkstationTranscriptEntry {
    return {
      ...extraProperties(json, ["actor", "event", "id", "recorded_at"]),
      actor: json["actor"],
      event: json["event"],
      id: json["id"],
      recordedAt: parseDateTime(json["recorded_at"]),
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
