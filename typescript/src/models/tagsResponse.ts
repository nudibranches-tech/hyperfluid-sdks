// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type TagResponse, TagResponseSerializer } from "./tagResponse.js";
/** Tags for a repository under a project the caller may pull from. */
export interface TagsResponse {
  /** Full repository path `<org-slug>/<project-name>/<image>`. */
  repository: string;
  tags: TagResponse[];
}

/** Converts `TagsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagsResponseSerializer = {
  parse(json: any, path = "$"): TagsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["repository", "tags"]),
      repository: decodeString(json["repository"], path, "repository"),
      tags: decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
        TagResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: TagsResponse): any {
    return {
      ...extraProperties(value, ["repository", "tags"]),
      repository: value.repository,
      tags: value.tags.map((item: any) => TagResponseSerializer.serialize(item)),
    };
  },
};
