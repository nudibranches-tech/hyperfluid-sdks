// this file is @generated
import { extraProperties } from "../json.js";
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
  /** Human title opencode renders (e.g. "Read README.md"). */
  title: string;
  /** Tool name (e.g. "read", "edit", "bash"). */
  tool: string;
}

/** Converts `MessagePartToolVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessagePartToolVariantSerializer = {
  parse(json: any): MessagePartToolVariant {
    return {
      ...extraProperties(json, [
        "call_id",
        "id",
        "input",
        "kind",
        "output",
        "status",
        "title",
        "tool",
      ]),
      callId: json["call_id"],
      id: json["id"],
      input: json["input"],
      kind: json["kind"] ?? "tool",
      output: json["output"],
      status: json["status"],
      title: json["title"],
      tool: json["tool"],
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
        "title",
        "tool",
      ]),
      call_id: value.callId,
      id: value.id,
      input: value.input,
      kind: value.kind ?? "tool",
      output: value.output,
      status: value.status,
      title: value.title,
      tool: value.tool,
    };
  },
};
