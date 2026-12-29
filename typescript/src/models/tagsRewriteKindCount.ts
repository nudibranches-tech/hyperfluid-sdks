// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** How many resources of one kind a tag rewrite changed or left as they were. */
export interface TagsRewriteKindCount {
  count: number;
  /** The tagged kind, as the organization tag view names it (`airflow`, `secret`…). */
  kind: string;
}

/** Converts `TagsRewriteKindCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagsRewriteKindCountSerializer = {
  parse(json: any, path = "$"): TagsRewriteKindCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "kind"]),
      count: decodeInteger(json["count"], path, "count"),
      kind: decodeString(json["kind"], path, "kind"),
    };
  },

  serialize(value: TagsRewriteKindCount): any {
    return {
      ...extraProperties(value, ["count", "kind"]),
      count: value.count,
      kind: value.kind,
    };
  },
};
