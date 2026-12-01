// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/** A tool invocation: read / edit / write / bash / grep / glob / list / ... */
export interface MessagePartToolVariant {
  /**
   * opencode tool-call id (`call_...`, `part.callID`). Lets a pending
   * interactive request (e.g. the `question` tool) be matched back to
   * the message part it came from, so the UI can render the prompt
   * inline in the thread.
   */
  callId?: string | null | undefined;
  /** opencode part id (`prt_...`); see `Text::id`. */
  id?: string | null | undefined;
  /** Tool input args, verbatim (e.g. `{ "filePath": "src/main.rs" }`). */
  input: { [key: string]: unknown };
  kind: "tool";
  /** Tool output text, truncated to keep payloads sane. */
  output: string;
  /** pending | running | completed | error */
  status: string;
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
        "id",
        "input",
        "kind",
        "output",
        "status",
        "summary",
        "title",
        "tool",
        "tool_kind",
      ]),
      callId:
        json["call_id"] != null
          ? decodeString(json["call_id"], path, "call_id")
          : json["call_id"],
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      input: decodeMap(json["input"], path, "input", (entry: any) => entry),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "tool")
          : "tool",
      output: decodeString(json["output"], path, "output"),
      status: decodeString(json["status"], path, "status"),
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
        "id",
        "input",
        "kind",
        "output",
        "status",
        "summary",
        "title",
        "tool",
        "toolKind",
      ]),
      call_id: value.callId,
      id: value.id,
      input: value.input,
      kind: value.kind ?? "tool",
      output: value.output,
      status: value.status,
      summary: value.summary,
      title: value.title,
      tool: value.tool,
      tool_kind: value.toolKind,
    };
  },
};
