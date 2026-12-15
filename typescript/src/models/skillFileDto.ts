// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A supporting file of a skill, such as `resources/container_app.md`. It lands
 * next to `SKILL.md` in the skill directory inside the workstation.
 */
export interface SkillFileDto {
  /** The file's text, at most 48 KiB. */
  content: string;
  /**
   * Path relative to the skill directory: at most 3 `/`-separated segments,
   * each starting and ending with a letter or digit and made of letters,
   * digits, `.`, `_` and `-` (no `__`). `SKILL.md` is reserved.
   */
  path: string;
}

/** Converts `SkillFileDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillFileDtoSerializer = {
  parse(json: any, path = "$"): SkillFileDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["content", "path"]),
      content: decodeString(json["content"], path, "content"),
      path: decodeString(json["path"], path, "path"),
    };
  },

  serialize(value: SkillFileDto): any {
    return {
      ...extraProperties(value, ["content", "path"]),
      content: value.content,
      path: value.path,
    };
  },
};
