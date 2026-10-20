// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Add a skill to a registry. */
export interface CreateSkillRequest {
  /** Markdown body, without YAML front matter. */
  content: string;
  /**
   * One-line summary. The operator puts it in the rendered front matter, so
   * it is what an agent reads when deciding whether to load the skill.
   */
  description?: string | null | undefined;
  /** Slug, same rules as a registry name. */
  name: string;
}

/** Converts `CreateSkillRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSkillRequestSerializer = {
  parse(json: any, path = "$"): CreateSkillRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "description", "name"]),
      content: decodeString(json["content"], path, "content"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: CreateSkillRequest): any {
    return {
      ...extraProperties(value, ["content", "description", "name"]),
      content: value.content,
      description: value.description,
      name: value.name,
    };
  },
};
