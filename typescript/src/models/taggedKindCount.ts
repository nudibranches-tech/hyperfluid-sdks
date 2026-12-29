// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type TaggedKind, TaggedKindSerializer } from "./taggedKind.js";
/** How many resources of one kind carry a tag, or were changed by a rewrite. */
export interface TaggedKindCount {
  count: number;
  kind: TaggedKind | (string & {});
}

/** Converts `TaggedKindCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaggedKindCountSerializer = {
  parse(json: any, path = "$"): TaggedKindCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["count", "kind"]),
      count: decodeInteger(json["count"], path, "count"),
      kind: TaggedKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: TaggedKindCount): any {
    return {
      ...extraProperties(value, ["count", "kind"]),
      count: value.count,
      kind: TaggedKindSerializer.serialize(value.kind),
    };
  },
};
