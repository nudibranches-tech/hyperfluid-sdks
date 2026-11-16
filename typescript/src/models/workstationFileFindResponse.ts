// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type WorkstationFile, WorkstationFileSerializer } from "./workstationFile.js";
/** The files of one clone whose path matches the query. */
export interface WorkstationFileFindResponse {
  /** Repo-relative paths, in the order git lists them (the client ranks). */
  matches: WorkstationFile[];
  /** The clone dir the paths are relative to. */
  repo: string;
  /** More files matched than `limit`. */
  truncated: boolean;
}

/** Converts `WorkstationFileFindResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationFileFindResponseSerializer = {
  parse(json: any, path = "$"): WorkstationFileFindResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["matches", "repo", "truncated"]),
      matches: decodeList(
        json["matches"],
        path,
        "matches",
        (item: any, p: string, i: number) =>
          WorkstationFileSerializer.parse(item, decodePath(p, i))
      ),
      repo: decodeString(json["repo"], path, "repo"),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: WorkstationFileFindResponse): any {
    return {
      ...extraProperties(value, ["matches", "repo", "truncated"]),
      matches: value.matches.map((item: any) =>
        WorkstationFileSerializer.serialize(item)
      ),
      repo: value.repo,
      truncated: value.truncated,
    };
  },
};
