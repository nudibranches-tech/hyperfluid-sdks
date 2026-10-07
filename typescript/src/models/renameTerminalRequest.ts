// this file is @generated
import { extraProperties } from "../json.js";

export interface RenameTerminalRequest {
  /**
   * New tmux session name. Must match the same charset as creation
   * (`[A-Za-z0-9_-]`, max 64); the server re-sanitizes regardless.
   */
  name: string;
}

/** Converts `RenameTerminalRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RenameTerminalRequestSerializer = {
  parse(json: any): RenameTerminalRequest {
    return {
      ...extraProperties(json, ["name"]),
      name: json["name"],
    };
  },

  serialize(value: RenameTerminalRequest): any {
    return {
      ...extraProperties(value, ["name"]),
      name: value.name,
    };
  },
};
