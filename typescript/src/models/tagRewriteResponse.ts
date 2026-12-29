// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type TaggedKindCount, TaggedKindCountSerializer } from "./taggedKindCount.js";

export interface TagRewriteResponse {
  dryRun: boolean;
  /**
   * Resources carrying a tag the caller may read but not edit, left as
   * they are, per kind. Resources the caller cannot read are never counted.
   */
  skipped: TaggedKindCount[];
  /** Resources changed (or, for a dry run, that would change), per kind. */
  updated: TaggedKindCount[];
}

/** Converts `TagRewriteResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagRewriteResponseSerializer = {
  parse(json: any, path = "$"): TagRewriteResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["dry_run", "skipped", "updated"]),
      dryRun: decodeBoolean(json["dry_run"], path, "dry_run"),
      skipped: decodeList(
        json["skipped"],
        path,
        "skipped",
        (item: any, p: string, i: number) =>
          TaggedKindCountSerializer.parse(item, decodePath(p, i))
      ),
      updated: decodeList(
        json["updated"],
        path,
        "updated",
        (item: any, p: string, i: number) =>
          TaggedKindCountSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: TagRewriteResponse): any {
    return {
      ...extraProperties(value, ["dryRun", "skipped", "updated"]),
      dry_run: value.dryRun,
      skipped: value.skipped.map((item: any) =>
        TaggedKindCountSerializer.serialize(item)
      ),
      updated: value.updated.map((item: any) =>
        TaggedKindCountSerializer.serialize(item)
      ),
    };
  },
};
