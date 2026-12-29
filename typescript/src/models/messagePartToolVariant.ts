// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject, decodeString } from "../decode.js";
/** A tool invocation: read / edit / write / bash / grep / glob / list / ... */
export interface MessagePartToolVariant {
  /**
   * opencode tool-call id (`call_...`, `part.callID`). Lets a pending
   * interactive request (e.g. the `question` tool) be matched back to
   * the message part it came from, so the UI can render the prompt
   * inline in the thread.
   */
  callId?: string | null | undefined;
  /**
   * The background command a shell call started, or was moved to while
   * the agent waited for it. Such a call runs until the command ends.
   */
  commandId?: string | null | undefined;
  /**
   * How long it took, in milliseconds; absent while it runs and on
   * engines that do not say.
   */
  durationMs?: number | null | undefined;
  /** The exit code of a shell command, once it ended. */
  exitCode?: number | null | undefined;
  /** Id of the part (`prt_...`). */
  id?: string | null | undefined;
  /** Tool input args, verbatim (e.g. `{ "filePath": "src/main.ts" }`). */
  input: { [key: string]: unknown };
  kind: "tool";
  /** Tool output text, truncated to keep payloads sane. */
  output: string;
  /**
   * The command the agent waits for, on a shell call that runs in the
   * foreground: what it has printed so far is read by that id.
   */
  shellId?: string | null | undefined;
  /**
   * When a sub-agent or a background command was launched (RFC 3339);
   * absent on other calls.
   */
  startedAt?: string | null | undefined;
  /**
   * pending | running | completed | error, or `cancelled` for a
   * sub-agent or a background command stopped before it ended.
   */
  status: string;
  /**
   * The agent session a sub-agent works in: its own conversation is
   * read by that id. Such a call runs until the sub-agent reports back.
   */
  subagentId?: string | null | undefined;
  /**
   * One line saying what the call does (the command, the file, the
   * pattern), for a row's label.
   */
  summary?: string | null | undefined;
  /** Human title opencode renders (e.g. "Read README.md"). */
  title: string;
  /** Tool name (e.g. "read", "edit", "bash"). */
  tool: string;
  /**
   * What the tool does, whatever the engine names it: `shell`, `read`,
   * `edit`, `write`, `grep`, `glob`, `fetch`, `search`, `subagent`,
   * `question`, `skill`, `execute` or `other`. Absent on engines that
   * do not say; the UI then reads `tool`.
   */
  toolKind?: string | null | undefined;
}

/** Converts `MessagePartToolVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartToolVariantSerializer = {
  parse(json: any, path = "$"): MessagePartToolVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "call_id",
        "command_id",
        "duration_ms",
        "exit_code",
        "id",
        "input",
        "kind",
        "output",
        "shell_id",
        "started_at",
        "status",
        "subagent_id",
        "summary",
        "title",
        "tool",
        "tool_kind",
      ]),
      callId:
        json["call_id"] != null
          ? decodeString(json["call_id"], path, "call_id")
          : json["call_id"],
      commandId:
        json["command_id"] != null
          ? decodeString(json["command_id"], path, "command_id")
          : json["command_id"],
      durationMs:
        json["duration_ms"] != null
          ? decodeInteger(json["duration_ms"], path, "duration_ms")
          : json["duration_ms"],
      exitCode:
        json["exit_code"] != null
          ? decodeInteger(json["exit_code"], path, "exit_code")
          : json["exit_code"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      input: decodeMap(json["input"], path, "input", (entry: any) => entry),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "tool")
          : "tool",
      output: decodeString(json["output"], path, "output"),
      shellId:
        json["shell_id"] != null
          ? decodeString(json["shell_id"], path, "shell_id")
          : json["shell_id"],
      startedAt:
        json["started_at"] != null
          ? decodeString(json["started_at"], path, "started_at")
          : json["started_at"],
      status: decodeString(json["status"], path, "status"),
      subagentId:
        json["subagent_id"] != null
          ? decodeString(json["subagent_id"], path, "subagent_id")
          : json["subagent_id"],
      summary:
        json["summary"] != null
          ? decodeString(json["summary"], path, "summary")
          : json["summary"],
      title: decodeString(json["title"], path, "title"),
      tool: decodeString(json["tool"], path, "tool"),
      toolKind:
        json["tool_kind"] != null
          ? decodeString(json["tool_kind"], path, "tool_kind")
          : json["tool_kind"],
    };
  },

  serialize(value: MessagePartToolVariant): any {
    return {
      ...extraProperties(value, [
        "callId",
        "commandId",
        "durationMs",
        "exitCode",
        "id",
        "input",
        "kind",
        "output",
        "shellId",
        "startedAt",
        "status",
        "subagentId",
        "summary",
        "title",
        "tool",
        "toolKind",
      ]),
      call_id: value.callId,
      command_id: value.commandId,
      duration_ms: value.durationMs,
      exit_code: value.exitCode,
      id: value.id,
      input: value.input,
      kind: value.kind ?? "tool",
      output: value.output,
      shell_id: value.shellId,
      started_at: value.startedAt,
      status: value.status,
      subagent_id: value.subagentId,
      summary: value.summary,
      title: value.title,
      tool: value.tool,
      tool_kind: value.toolKind,
    };
  },
};
