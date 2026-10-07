// this file is @generated
import { extraProperties } from "../json.js";
import {
  type AiAgentSessionSummary,
  AiAgentSessionSummarySerializer,
} from "./aiAgentSessionSummary.js";

export interface AiAgentSessionsResponse {
  sessions: AiAgentSessionSummary[];
}

/** Converts `AiAgentSessionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionsResponseSerializer = {
  parse(json: any): AiAgentSessionsResponse {
    return {
      ...extraProperties(json, ["sessions"]),
      sessions: json["sessions"].map((item: any) =>
        AiAgentSessionSummarySerializer.parse(item)
      ),
    };
  },

  serialize(value: AiAgentSessionsResponse): any {
    return {
      ...extraProperties(value, ["sessions"]),
      sessions: value.sessions.map((item: any) =>
        AiAgentSessionSummarySerializer.serialize(item)
      ),
    };
  },
};
