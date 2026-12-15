// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SkillFileDto, SkillFileDtoSerializer } from "./skillFileDto.js";
/** Add a skill to a registry. */
export interface CreateSkillRequest {
  /** Markdown body, without YAML front matter. */
  content: string;
  /**
   * One-line summary. The operator puts it in the rendered front matter, so
   * it is what an agent reads when deciding whether to load the skill.
   */
  description?: string | null | undefined;
  /** Supporting files created with the skill. Defaults to none. */
  files?: SkillFileDto[] | undefined;
  /** Slug, same rules as a registry name. */
  name: string;
}

/** Converts `CreateSkillRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSkillRequestSerializer = {
  parse(json: any, path = "$"): CreateSkillRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "description", "files", "name"]),
      content: decodeString(json["content"], path, "content"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      files:
        json["files"] != null
          ? decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
              SkillFileDtoSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreateSkillRequest): any {
    return {
      ...extraProperties(value, ["content", "description", "files", "name"]),
      content: value.content,
      description: value.description,
      files:
        value.files != null
          ? value.files.map((item: any) => SkillFileDtoSerializer.serialize(item))
          : undefined,
      name: value.name,
    };
  },
};
