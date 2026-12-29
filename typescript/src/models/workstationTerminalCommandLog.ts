// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Audit payload for one command line submitted in a workstation terminal. */
export interface WorkstationTerminalCommandLog {
  /**
   * Agent CLI the terminal was launched with (`claude`), when it is an
   * agent terminal rather than a shell.
   */
  agentCli?: string | null | undefined;
  /**
   * The counter met something it does not model (history recall, tab
   * completion, an unmodelled control sequence), so `visible_len` may not
   * describe what the shell actually ran.
   */
  approximate: boolean;
  /** The terminal WebSocket this line arrived on. See `sequence`. */
  connectionId: string;
  /** Id of the workstation. */
  resourceId: string;
  /** Position of this line within one WebSocket connection, from 1. */
  sequence: number;
  /** tmux session the line was typed into; absent for a plain login shell. */
  tmuxSession?: string | null | undefined;
  /** Characters submitted on the line. */
  visibleLen: number;
  workstationId: string;
  workstationName: string;
}

/** Converts `WorkstationTerminalCommandLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationTerminalCommandLogSerializer = {
  parse(json: any, path = "$"): WorkstationTerminalCommandLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "agent_cli",
        "approximate",
        "connection_id",
        "resource_id",
        "sequence",
        "tmux_session",
        "visible_len",
        "workstation_id",
        "workstation_name",
      ]),
      agentCli:
        json["agent_cli"] != null
          ? decodeString(json["agent_cli"], path, "agent_cli")
          : json["agent_cli"],
      approximate: decodeBoolean(json["approximate"], path, "approximate"),
      connectionId: decodeString(json["connection_id"], path, "connection_id"),
      resourceId: decodeString(json["resource_id"], path, "resource_id"),
      sequence: decodeInteger(json["sequence"], path, "sequence"),
      tmuxSession:
        json["tmux_session"] != null
          ? decodeString(json["tmux_session"], path, "tmux_session")
          : json["tmux_session"],
      visibleLen: decodeInteger(json["visible_len"], path, "visible_len"),
      workstationId: decodeString(json["workstation_id"], path, "workstation_id"),
      workstationName: decodeString(json["workstation_name"], path, "workstation_name"),
    };
  },

  serialize(value: WorkstationTerminalCommandLog): any {
    return {
      ...extraProperties(value, [
        "agentCli",
        "approximate",
        "connectionId",
        "resourceId",
        "sequence",
        "tmuxSession",
        "visibleLen",
        "workstationId",
        "workstationName",
      ]),
      agent_cli: value.agentCli,
      approximate: value.approximate,
      connection_id: value.connectionId,
      resource_id: value.resourceId,
      sequence: value.sequence,
      tmux_session: value.tmuxSession,
      visible_len: value.visibleLen,
      workstation_id: value.workstationId,
      workstation_name: value.workstationName,
    };
  },
};
