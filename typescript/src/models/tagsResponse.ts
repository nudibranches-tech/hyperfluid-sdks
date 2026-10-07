// this file is @generated
import { extraProperties } from "../json.js";
import { type TagResponse, TagResponseSerializer } from "./tagResponse.js";
/** Tags for a repository under a project the caller may pull from. */
export interface TagsResponse {
  /** Full repository path `<org-slug>/<project-name>/<image>`. */
  repository: string;
  tags: TagResponse[];
}

/** Converts `TagsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TagsResponseSerializer = {
  parse(json: any): TagsResponse {
    return {
      ...extraProperties(json, ["repository", "tags"]),
      repository: json["repository"],
      tags: json["tags"].map((item: any) => TagResponseSerializer.parse(item)),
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
