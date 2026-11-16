// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type WorkstationSearchMatch,
  WorkstationSearchMatchSerializer,
} from "./workstationSearchMatch.js";
/** The matches of one clone. */
export interface WorkstationSearchResponse {
  matches: WorkstationSearchMatch[];
  /** The clone dir the paths are relative to. */
  repo: string;
  /** The search ran out of time (10 s): `matches` is what it found so far. */
  timedOut: boolean;
  /** There were more matches than `limit`, or than the answer could hold. */
  truncated: boolean;
}

/** Converts `WorkstationSearchResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationSearchResponseSerializer = {
  parse(json: any, path = "$"): WorkstationSearchResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["matches", "repo", "timed_out", "truncated"]),
      matches: decodeList(
        json["matches"],
        path,
        "matches",
        (item: any, p: string, i: number) =>
          WorkstationSearchMatchSerializer.parse(item, decodePath(p, i))
      ),
      repo: decodeString(json["repo"], path, "repo"),
      timedOut: decodeBoolean(json["timed_out"], path, "timed_out"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: WorkstationSearchResponse): any {
    return {
      ...extraProperties(value, ["matches", "repo", "timedOut", "truncated"]),
      matches: value.matches.map((item: any) =>
        WorkstationSearchMatchSerializer.serialize(item)
      ),
      repo: value.repo,
      timed_out: value.timedOut,
      truncated: value.truncated,
    };
  },
};
