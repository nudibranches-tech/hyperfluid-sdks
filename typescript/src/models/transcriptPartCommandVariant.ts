// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeMap,
  decodeObject,
  decodeString,
} from "../decode.js";
/** A tool call: a command, a read, a search… with its input and its output. */
export interface TranscriptPartCommandVariant {
  /**
   * When the call began and ended: the step's duration. Absent for a transcript kept before
   * the parts carried their time, and the end while the call runs.
   */
  at?: Date | null | undefined;
  endedAt?: Date | null | undefined;
  input: { [key: string]: unknown };
  kind: "command";
  output: string;
  /** `pending`, `running`, `completed`, `error` or `refused` (the call was refused permission). */
  status: string;
  /**
   * The subagent session (a `task` the Builder started) the part belongs to; absent for the
   * Builder's own session. Its tokens and time are the run's.
   */
  subagent?: string | null | undefined;
  /** The line opencode shows for it ("Read README.md"). */
  title: string;
  /** `bash`, `read`, `grep`… */
  tool: string;
  truncated?: boolean | undefined;
}

/** Converts `TranscriptPartCommandVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptPartCommandVariantSerializer = {
  parse(json: any, path = "$"): TranscriptPartCommandVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "ended_at",
        "input",
        "kind",
        "output",
        "status",
        "subagent",
        "title",
        "tool",
        "truncated",
      ]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      endedAt:
        json["ended_at"] != null
          ? decodeDateTime(json["ended_at"], path, "ended_at")
          : json["ended_at"],
      input: decodeMap(json["input"], path, "input", (entry: any) => entry),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "command")
          : "command",
      output: decodeString(json["output"], path, "output"),
      status: decodeString(json["status"], path, "status"),
      subagent:
        json["subagent"] != null
          ? decodeString(json["subagent"], path, "subagent")
          : json["subagent"],
      title: decodeString(json["title"], path, "title"),
      tool: decodeString(json["tool"], path, "tool"),
      truncated:
        json["truncated"] != null
          ? decodeBoolean(json["truncated"], path, "truncated")
          : undefined,
    };
  },

  serialize(value: TranscriptPartCommandVariant): any {
    return {
      ...extraProperties(value, [
        "at",
        "endedAt",
        "input",
        "kind",
        "output",
        "status",
        "subagent",
        "title",
        "tool",
        "truncated",
      ]),
      at: value.at,
      ended_at: value.endedAt,
      input: value.input,
      kind: value.kind ?? "command",
      output: value.output,
      status: value.status,
      subagent: value.subagent,
      title: value.title,
      tool: value.tool,
      truncated: value.truncated,
    };
  },
};
