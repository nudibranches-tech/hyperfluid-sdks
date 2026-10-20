// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AiAgentSessionSummary,
  AiAgentSessionSummarySerializer,
} from "./aiAgentSessionSummary.js";

export interface AiAgentSessionsResponse {
  sessions: AiAgentSessionSummary[];
}

/** Converts `AiAgentSessionsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentSessionsResponseSerializer = {
  parse(json: any, path = "$"): AiAgentSessionsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["sessions"]),
      sessions: decodeList(
        json["sessions"],
        path,
        "sessions",
        (item: any, p: string, i: number) =>
          AiAgentSessionSummarySerializer.parse(item, decodePath(p, i))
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
