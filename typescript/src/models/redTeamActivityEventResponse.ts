// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * One tool call of an audit agent. Tokens only: an agent label of the
 * runner's (`coordinator`, `agent-<n>`), a tool, and what it worked on (a path
 * in the audited repository, or under `out/`, `prior/`, `skill/`; a search
 * pattern; the kind of agent a `task` delegated to). Never the model's prose.
 * Render it as text.
 */
export interface RedTeamActivityEventResponse {
  agent: string;
  at: Date;
  target?: string | null | undefined;
  /**
   * `read`, `grep`, `glob`, `list`, `task`, `write`, `edit`, `todowrite`
   * or `hf_validate`.
   */
  tool: string;
}

/** Converts `RedTeamActivityEventResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamActivityEventResponseSerializer = {
  parse(json: any, path = "$"): RedTeamActivityEventResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["agent", "at", "target", "tool"]),
      agent: decodeString(json["agent"], path, "agent"),
      at: decodeDateTime(json["at"], path, "at"),
      target:
        json["target"] != null
          ? decodeString(json["target"], path, "target")
          : json["target"],
      tool: decodeString(json["tool"], path, "tool"),
    };
  },

  serialize(value: RedTeamActivityEventResponse): any {
    return {
      ...extraProperties(value, ["agent", "at", "target", "tool"]),
      agent: value.agent,
      at: value.at,
      target: value.target,
      tool: value.tool,
    };
  },
};
