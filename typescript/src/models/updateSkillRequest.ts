// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SkillFileDto, SkillFileDtoSerializer } from "./skillFileDto.js";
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
  /**
   * Absent keeps the stored supporting files. Present REPLACES the whole set
   * (an empty list removes them all).
   */
  files?: SkillFileDto[] | null | undefined;
}

/** Converts `UpdateSkillRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateSkillRequestSerializer = {
  parse(json: any, path = "$"): UpdateSkillRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "description", "files"]),
      content:
        json["content"] != null
          ? decodeString(json["content"], path, "content")
          : json["content"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      files:
        json["files"] != null
          ? decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
              SkillFileDtoSerializer.parse(item, decodePath(p, i))
            )
          : json["files"],
    };
  },

  serialize(value: UpdateSkillRequest): any {
    return {
      ...extraProperties(value, ["content", "description", "files"]),
      content: value.content,
      description: value.description,
      files:
        value.files != null
          ? value.files.map((item: any) => SkillFileDtoSerializer.serialize(item))
          : value.files,
    };
  },
};
