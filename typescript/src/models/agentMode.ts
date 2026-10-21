// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An opencode agent/mode the user can switch between (Build, Plan, ...). The
 * chat toolbar renders one toggle per primary agent.
 */
export interface AgentMode {
  /** One-line description from opencode. */
  description: string;
  /** "primary" (user-launchable) or "subagent" (callable by others). */
  mode: string;
  /** opencode agent name (e.g. "build", "plan"). */
  name: string;
}

/** Converts `AgentMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentModeSerializer = {
  parse(json: any, path = "$"): AgentMode {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "mode", "name"]),
      description: decodeString(json["description"], path, "description"),
      mode: decodeString(json["mode"], path, "mode"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: AgentMode): any {
    return {
      ...extraProperties(value, ["description", "mode", "name"]),
      description: value.description,
      mode: value.mode,
      name: value.name,
    };
  },
};
