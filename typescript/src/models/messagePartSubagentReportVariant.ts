// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** What a sub-agent reported back at the end of a round of work. */
export interface MessagePartSubagentReportVariant {
  /** The agent that ran, e.g. `Explore`. */
  agent: string;
  /** The few words the task was given. */
  description: string;
  /** How long it took since it was asked, in milliseconds. */
  durationMs?: number | null | undefined;
  /** Id of the engine's message. */
  id?: string | null | undefined;
  kind: "subagent_report";
  /** completed | error | cancelled */
  status: string;
  /** The agent session it worked in. */
  subagentId: string;
  /** Its answer (markdown) or why it failed; empty when it said nothing. */
  text: string;
}

/** Converts `MessagePartSubagentReportVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartSubagentReportVariantSerializer = {
  parse(json: any, path = "$"): MessagePartSubagentReportVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent",
        "description",
        "duration_ms",
        "id",
        "kind",
        "status",
        "subagent_id",
        "text",
      ]),
      agent: decodeString(json["agent"], path, "agent"),
      description: decodeString(json["description"], path, "description"),
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "subagent_report")
          : "subagent_report",
      status: decodeString(json["status"], path, "status"),
      subagentId: decodeString(json["subagent_id"], path, "subagent_id"),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: MessagePartSubagentReportVariant): any {
    return {
      ...extraProperties(value, [
        "agent",
        "description",
        "durationMs",
        "id",
        "kind",
        "status",
        "subagentId",
        "text",
      ]),
      agent: value.agent,
      description: value.description,
      duration_ms: value.durationMs,
      id: value.id,
      kind: value.kind ?? "subagent_report",
      status: value.status,
      subagent_id: value.subagentId,
      text: value.text,
    };
  },
};
