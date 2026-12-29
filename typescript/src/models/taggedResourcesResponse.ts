// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TaggedResource, TaggedResourceSerializer } from "./taggedResource.js";

export interface TaggedResourcesResponse {
  /**
   * The resources, ordered by kind, then id. Fewer than
   * `per_page`, or none, does not mean the end: `next_cursor` does.
   */
  items: TaggedResource[];
  /**
   * Pass it back as `cursor`, with the same tags and kinds, for what
   * follows. `null` when nothing does. When present, keep going, even
   * after an empty page: only a part of the matches was examined.
   */
  nextCursor?: string | null | undefined;
}

/** Converts `TaggedResourcesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TaggedResourcesResponseSerializer = {
  parse(json: any, path = "$"): TaggedResourcesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "next_cursor"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        TaggedResourceSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
    };
  },

  serialize(value: TaggedResourcesResponse): any {
    return {
      ...extraProperties(value, ["items", "nextCursor"]),
      items: value.items.map((item: any) => TaggedResourceSerializer.serialize(item)),
      next_cursor: value.nextCursor,
    };
  },
};
