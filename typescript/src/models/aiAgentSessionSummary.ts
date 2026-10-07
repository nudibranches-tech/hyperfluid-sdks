// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** One chat conversation in the list. */
export interface AiAgentSessionSummary {
  createdAt: Date;
  id: string;
  /**
   * Always `web` on this endpoint — carried through from the agent rather than
   * stripped, so a client can assert it.
   */
  interface: string;
  lastActivityAt: Date;
  /**
   * The opening question, or the mail subject for a thread. Absent for a
   * conversation that has not been titled yet.
   */
  title?: string | null | undefined;
  /** Messages stored, counting both sides. */
  turns: number;
}

/** Converts `AiAgentSessionSummary` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionSummarySerializer = {
  parse(json: any): AiAgentSessionSummary {
    return {
      ...extraProperties(json, [
        "created_at",
        "id",
        "interface",
        "last_activity_at",
        "title",
        "turns",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      id: json["id"],
      interface: json["interface"],
      lastActivityAt: parseDateTime(json["last_activity_at"]),
      title: json["title"],
      turns: json["turns"],
    };
  },

  serialize(value: AiAgentSessionSummary): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "id",
        "interface",
        "lastActivityAt",
        "title",
        "turns",
      ]),
      created_at: value.createdAt,
      id: value.id,
      interface: value.interface,
      last_activity_at: value.lastActivityAt,
      title: value.title,
      turns: value.turns,
    };
  },
};
