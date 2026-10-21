// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ChangelogEntryResponse,
  ChangelogEntryResponseSerializer,
} from "./changelogEntryResponse.js";

export interface ListChangelogsResponse {
  /** Newest first. */
  entries: ChangelogEntryResponse[];
}

/** Converts `ListChangelogsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ListChangelogsResponseSerializer = {
  parse(json: any, path = "$"): ListChangelogsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entries"]),
      entries: decodeList(
        json["entries"],
        path,
        "entries",
        (item: any, p: string, i: number) =>
          ChangelogEntryResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ListChangelogsResponse): any {
    return {
      ...extraProperties(value, ["entries"]),
      entries: value.entries.map((item: any) =>
        ChangelogEntryResponseSerializer.serialize(item)
      ),
    };
  },
};
