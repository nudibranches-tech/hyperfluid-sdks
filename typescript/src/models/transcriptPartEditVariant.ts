// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** A file the Builder edited, with its unified diff. */
export interface TranscriptPartEditVariant {
  at?: Date | null | undefined;
  diff: string;
  endedAt?: Date | null | undefined;
  kind: "edit";
  path: string;
  /**
   * The subagent session (a `task` the Builder started) the part belongs to; absent for the
   * Builder's own session. Its tokens and time are the run's.
   */
  subagent?: string | null | undefined;
  truncated?: boolean | undefined;
}

/** Converts `TranscriptPartEditVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const TranscriptPartEditVariantSerializer = {
  parse(json: any, path = "$"): TranscriptPartEditVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "diff",
        "ended_at",
        "kind",
        "path",
        "subagent",
        "truncated",
      ]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      diff: decodeString(json["diff"], path, "diff"),
      endedAt:
        json["ended_at"] != null
          ? decodeDateTime(json["ended_at"], path, "ended_at")
          : json["ended_at"],
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "edit")
          : "edit",
      path: decodeString(json["path"], path, "path"),
      subagent:
        json["subagent"] != null
          ? decodeString(json["subagent"], path, "subagent")
          : json["subagent"],
      truncated:
        json["truncated"] != null
          ? decodeBoolean(json["truncated"], path, "truncated")
          : undefined,
    };
  },

  serialize(value: TranscriptPartEditVariant): any {
    return {
      ...extraProperties(value, [
        "at",
        "diff",
        "endedAt",
        "kind",
        "path",
        "subagent",
        "truncated",
      ]),
      at: value.at,
      diff: value.diff,
      ended_at: value.endedAt,
      kind: value.kind ?? "edit",
      path: value.path,
      subagent: value.subagent,
      truncated: value.truncated,
    };
  },
};
