// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SourceSyncEvent, SourceSyncEventSerializer } from "./sourceSyncEvent.js";

export interface ImageSourceSyncsPage {
  /** Newest first. */
  items: SourceSyncEvent[];
  /** Pass back as `cursor` for the next page; absent on the last one. */
  nextCursor?: string | null | undefined;
}

/** Converts `ImageSourceSyncsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageSourceSyncsPageSerializer = {
  parse(json: any, path = "$"): ImageSourceSyncsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["items", "next_cursor"]),
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        SourceSyncEventSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
    };
  },

  serialize(value: ImageSourceSyncsPage): any {
    return {
      ...extraProperties(value, ["items", "nextCursor"]),
      items: value.items.map((item: any) => SourceSyncEventSerializer.serialize(item)),
      next_cursor: value.nextCursor,
    };
  },
};
