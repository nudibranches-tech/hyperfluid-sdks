// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type CrawlStateKind, CrawlStateKindSerializer } from "./crawlStateKind.js";
/** The discover crawl of `main`'s Build. */
export interface CrawlState {
  at?: Date | null | undefined;
  buildId?: string | null | undefined;
  /** The commit of `main` the Build built. */
  commitSha?: string | null | undefined;
  /** The page templates it found. */
  pages?: number | undefined;
  /**
   * Why it was not asked or failed: `no_capture`, `no_build`, `build_not_built`,
   * `screens_captured`, `build_repo_outdated`, or the error in words.
   */
  reason?: string | null | undefined;
  state: CrawlStateKind | (string & {});
}

/** Converts `CrawlState` values from (`parse`) and to (`serialize`) their JSON form. */
export const CrawlStateSerializer = {
  parse(json: any, path = "$"): CrawlState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "at",
        "build_id",
        "commit_sha",
        "pages",
        "reason",
        "state",
      ]),
      at: json["at"] != null ? decodeDateTime(json["at"], path, "at") : json["at"],
      buildId:
        json["build_id"] != null
          ? decodeString(json["build_id"], path, "build_id")
          : json["build_id"],
      commitSha:
        json["commit_sha"] != null
          ? decodeString(json["commit_sha"], path, "commit_sha")
          : json["commit_sha"],
      pages:
        json["pages"] != null ? decodeInteger(json["pages"], path, "pages") : undefined,
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      state: CrawlStateKindSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: CrawlState): any {
    return {
      ...extraProperties(value, [
        "at",
        "buildId",
        "commitSha",
        "pages",
        "reason",
        "state",
      ]),
      at: value.at,
      build_id: value.buildId,
      commit_sha: value.commitSha,
      pages: value.pages,
      reason: value.reason,
      state: CrawlStateKindSerializer.serialize(value.state),
    };
  },
};
