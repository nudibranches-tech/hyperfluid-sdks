// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Live progress, read from the CR's status while the run is active. */
export interface RedTeamRunProgressResponse {
  agentsSpent: number;
  /** 0 to 6, informational. */
  skillPhase: number;
}

/** Converts `RedTeamRunProgressResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunProgressResponseSerializer = {
  parse(json: any, path = "$"): RedTeamRunProgressResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["agents_spent", "skill_phase"]),
      agentsSpent: decodeInteger(json["agents_spent"], path, "agents_spent"),
      skillPhase: decodeInteger(json["skill_phase"], path, "skill_phase"),
    };
  },

  serialize(value: RedTeamRunProgressResponse): any {
    return {
      ...extraProperties(value, ["agentsSpent", "skillPhase"]),
      agents_spent: value.agentsSpent,
      skill_phase: value.skillPhase,
    };
  },
};
