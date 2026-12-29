// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type TaggedKindCount, TaggedKindCountSerializer } from "./taggedKindCount.js";
/** One tag of the organization, as the caller may read it. */
export interface OrgTag {
  /** The part before the first `:`, when the tag reads as key:value. */
  key?: string | null | undefined;
  /** The same count per kind, in kind order. */
  kinds: TaggedKindCount[];
  tag: string;
  /** Distinct resources the caller can read that carry it. */
  total: number;
  /** The part after the first `:`, when the tag reads as key:value. */
  value?: string | null | undefined;
}

/** Converts `OrgTag` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgTagSerializer = {
  parse(json: any, path = "$"): OrgTag {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "kinds", "tag", "total", "value"]),
      key: json["key"] != null ? decodeString(json["key"], path, "key") : json["key"],
      kinds: decodeList(json["kinds"], path, "kinds", (item: any, p: string, i: number) =>
        TaggedKindCountSerializer.parse(item, decodePath(p, i))
      ),
      tag: decodeString(json["tag"], path, "tag"),
      total: decodeInteger(json["total"], path, "total"),
      value:
        json["value"] != null
          ? decodeString(json["value"], path, "value")
          : json["value"],
    };
  },

  serialize(value: OrgTag): any {
    return {
      ...extraProperties(value, ["key", "kinds", "tag", "total", "value"]),
      key: value.key,
      kinds: value.kinds.map((item: any) => TaggedKindCountSerializer.serialize(item)),
      tag: value.tag,
      total: value.total,
      value: value.value,
    };
  },
};
