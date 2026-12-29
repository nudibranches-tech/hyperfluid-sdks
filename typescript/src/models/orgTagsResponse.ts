// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type OrgTag, OrgTagSerializer } from "./orgTag.js";

export interface OrgTagsResponse {
  /** Most used first, then by tag. */
  tags: OrgTag[];
  /** Whether more tags matched than `limit` returned. */
  truncated: boolean;
}

/** Converts `OrgTagsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgTagsResponseSerializer = {
  parse(json: any, path = "$"): OrgTagsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["tags", "truncated"]),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        OrgTagSerializer.parse(item, decodePath(p, i))
      ),
      truncated: decodeBoolean(json["truncated"], path, "truncated"),
    };
  },

  serialize(value: OrgTagsResponse): any {
    return {
      ...extraProperties(value, ["tags", "truncated"]),
      tags: value.tags.map((item: any) => OrgTagSerializer.serialize(item)),
      truncated: value.truncated,
    };
  },
};
