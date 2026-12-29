// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type TagsRewriteLog, TagsRewriteLogSerializer } from "./tagsRewriteLog.js";
/**
 * A member renamed, merged or deleted a tag across the organization's
 * resources. One event per rewrite,
 * written after the commit; it carries counts per kind, never resource
 * ids. The actor is the request's `oauth_id`.
 */
export interface AuditLogEventTagsRewriteVariant {
  data: TagsRewriteLog;
  type: "tags_rewrite";
}

/** Converts `AuditLogEventTagsRewriteVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventTagsRewriteVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventTagsRewriteVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: TagsRewriteLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "tags_rewrite")
          : "tags_rewrite",
    };
  },

  serialize(value: AuditLogEventTagsRewriteVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: TagsRewriteLogSerializer.serialize(value.data),
      type: value.type ?? "tags_rewrite",
    };
  },
};
