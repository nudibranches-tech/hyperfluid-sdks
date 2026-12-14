// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CheckResult, CheckResultSerializer } from "./checkResult.js";
/** The results of one run on Preview, bound to the release it ran against. */
export interface CheckRun {
  contentHash: string;
  ranAt: Date;
  ranBy: string;
  releaseId: string;
  results: CheckResult[];
}

/** Converts `CheckRun` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckRunSerializer = {
  parse(json: any, path = "$"): CheckRun {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "content_hash",
        "ran_at",
        "ran_by",
        "release_id",
        "results",
      ]),
      contentHash: decodeString(json["content_hash"], path, "content_hash"),
      ranAt: decodeDateTime(json["ran_at"], path, "ran_at"),
      ranBy: decodeString(json["ran_by"], path, "ran_by"),
      releaseId: decodeString(json["release_id"], path, "release_id"),
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          CheckResultSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: CheckRun): any {
    return {
      ...extraProperties(value, [
        "contentHash",
        "ranAt",
        "ranBy",
        "releaseId",
        "results",
      ]),
      content_hash: value.contentHash,
      ran_at: value.ranAt,
      ran_by: value.ranBy,
      release_id: value.releaseId,
      results: value.results.map((item: any) => CheckResultSerializer.serialize(item)),
    };
  },
};
