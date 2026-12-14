// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type WaitingKind, WaitingKindSerializer } from "./waitingKind.js";
/** A Build waiting for a runner: why, in the scheduler's or the runner's own words, and since when. */
export interface BuildWaiting {
  /** "0/3 nodes: Insufficient memory", "0/1 runner pod(s) ready", "1 of 1 runners online". */
  detail?: string | null | undefined;
  kind: WaitingKind | (string & {});
  /** The runner the detail is about. */
  runner?: string | null | undefined;
  /** When the Build was asked of the build repository. */
  since: Date;
}

/** Converts `BuildWaiting` values from (`parse`) and to (`serialize`) their JSON form. */
export const BuildWaitingSerializer = {
  parse(json: any, path = "$"): BuildWaiting {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["detail", "kind", "runner", "since"]),
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      kind: WaitingKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      runner:
        json["runner"] != null
          ? decodeString(json["runner"], path, "runner")
          : json["runner"],
      since: decodeDateTime(json["since"], path, "since"),
    };
  },

  serialize(value: BuildWaiting): any {
    return {
      ...extraProperties(value, ["detail", "kind", "runner", "since"]),
      detail: value.detail,
      kind: WaitingKindSerializer.serialize(value.kind),
      runner: value.runner,
      since: value.since,
    };
  },
};
