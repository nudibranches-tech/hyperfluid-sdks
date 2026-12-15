// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TranscriptRole, TranscriptRoleSerializer } from "./transcriptRole.js";
/** A message: the prompt, or the Builder's words (markdown). */
export interface TranscriptPartMessageVariant {
  /** When the part began. */
  at?: Date | null | undefined;
  /** When it ended, when the Builder's session says. */
  endedAt?: Date | null | undefined;
  kind: "message";
  role: TranscriptRole | (string & {});
  /**
   * The subagent session (a `task` the Builder started) the part belongs to; absent for the
   * Builder's own session. Its tokens and time are the run's.
   */
  subagent?: string | null | undefined;
  text: string;
  truncated?: boolean | undefined;
}

/** Converts `TranscriptPartMessageVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptPartMessageVariantSerializer = {
  parse(json: any, path = "$"): TranscriptPartMessageVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "ended_at",
        "kind",
        "role",
        "subagent",
        "text",
        "truncated",
      ]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      endedAt:
        json["ended_at"] != null
          ? decodeDateTime(json["ended_at"], path, "ended_at")
          : json["ended_at"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "message")
          : "message",
      role: TranscriptRoleSerializer.parse(json["role"], decodePath(path, "role")),
      subagent:
        json["subagent"] != null
          ? decodeString(json["subagent"], path, "subagent")
          : json["subagent"],
      text: decodeString(json["text"], path, "text"),
      truncated:
        json["truncated"] != null
          ? decodeBoolean(json["truncated"], path, "truncated")
          : undefined,
    };
  },

  serialize(value: TranscriptPartMessageVariant): any {
    return {
      ...extraProperties(value, [
        "at",
        "endedAt",
        "kind",
        "role",
        "subagent",
        "text",
        "truncated",
      ]),
      at: value.at,
      ended_at: value.endedAt,
      kind: value.kind ?? "message",
      role: TranscriptRoleSerializer.serialize(value.role),
      subagent: value.subagent,
      text: value.text,
      truncated: value.truncated,
    };
  },
};
