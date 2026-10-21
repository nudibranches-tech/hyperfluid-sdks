// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for one command line submitted in a workstation terminal.
 *
 * METADATA ONLY, and that is a deliberate contract rather than a limitation
 * to be lifted quietly. There is no field for the command text, so no defect
 * in the capture path can put a password into an audit record. See
 * `domain::workstation_audit::terminal_capture` for why the previous,
 * content-carrying design was withdrawn, and ADR-0045 D2 for the shell-hook
 * mechanism that is the supported route to content.
 *
 * What a reviewer gets: who was at a terminal, when, in which session, and at
 * what volume. What they do not get: what was run. Do not describe this event
 * as a command history.
 */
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
  /** The terminal WebSocket this line arrived on. See [`Self::sequence`]. */
  connectionId: string;
  /** See [`WorkstationAgentRequestLog::resource_id`]. */
  resourceId: string;
  /**
   * Position of this line within one WebSocket connection, from 1.
   *
   * Scoped to `connection_id`, not to the tmux session: a tmux session
   * outlives its sockets, so a sequence restarting at 1 is a reconnect and
   * not a gap. Without the pair, a reviewer cannot tell those apart.
   */
  sequence: number;
  /** tmux session the line was typed into; `None` for a plain login shell. */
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
