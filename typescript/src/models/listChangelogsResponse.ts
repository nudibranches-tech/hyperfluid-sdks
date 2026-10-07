// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ListChangelogsResponse {
    return {
      ...extraProperties(json, ["entries"]),
      entries: json["entries"].map((item: any) =>
        ChangelogEntryResponseSerializer.parse(item)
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
