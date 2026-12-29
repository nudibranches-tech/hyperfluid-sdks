// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TagsRewriteKindCount,
  TagsRewriteKindCountSerializer,
} from "./tagsRewriteKindCount.js";
/**
 * Audit payload for a rename, merge or delete of a tag across the
 * organization. No resource is named: the counts are those
 * the caller's own scope let through.
 */
export interface TagsRewriteLog {
  /** `rename`, `merge` or `delete`. */
  action: string;
  /** The tags removed. */
  from: string[];
  /** Resources the caller may read but not edit, left as they were, per kind. */
  skipped: TagsRewriteKindCount[];
  /** The tag put in their place; absent for a delete. */
  to?: string | null | undefined;
  /** Resources changed, per kind. */
  updated: TagsRewriteKindCount[];
}

/** Converts `TagsRewriteLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagsRewriteLogSerializer = {
  parse(json: any, path = "$"): TagsRewriteLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "from", "skipped", "to", "updated"]),
      action: decodeString(json["action"], path, "action"),
      from: decodeList(json["from"], path, "from", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      skipped: decodeList(
        json["skipped"],
        path,
        "skipped",
        (item: any, p: string, i: number) =>
          TagsRewriteKindCountSerializer.parse(item, decodePath(p, i))
      ),
      to: json["to"] != null ? decodeString(json["to"], path, "to") : json["to"],
      updated: decodeList(
        json["updated"],
        path,
        "updated",
        (item: any, p: string, i: number) =>
          TagsRewriteKindCountSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: TagsRewriteLog): any {
    return {
      ...extraProperties(value, ["action", "from", "skipped", "to", "updated"]),
      action: value.action,
      from: value.from,
      skipped: value.skipped.map((item: any) =>
        TagsRewriteKindCountSerializer.serialize(item)
      ),
      to: value.to,
      updated: value.updated.map((item: any) =>
        TagsRewriteKindCountSerializer.serialize(item)
      ),
    };
  },
};
