// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Patch a skill. `name` is absent by design — it is immutable (it is the
 * ConfigMap key and half of the `<registry>--<skill>` identity agents resolve
 * skills by).
 */
export interface UpdateSkillRequest {
  /**
   * Replaces the body when present. Never cleared: a skill with no body is
   * not a skill.
   */
  content?: string | null | undefined;
  /** Empty string clears it. */
  description?: string | null | undefined;
}

/** Converts `UpdateSkillRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSkillRequestSerializer = {
  parse(json: any, path = "$"): UpdateSkillRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "description"]),
      content:
        json["content"] != null
          ? decodeString(json["content"], path, "content")
          : json["content"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
    };
  },

  serialize(value: UpdateSkillRequest): any {
    return {
      ...extraProperties(value, ["content", "description"]),
      content: value.content,
      description: value.description,
    };
  },
};
