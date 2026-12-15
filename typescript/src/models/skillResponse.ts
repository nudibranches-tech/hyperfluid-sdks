// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SkillFileDto, SkillFileDtoSerializer } from "./skillFileDto.js";
/**
 * One skill of a registry, with its markdown body.
 *
 * `content` is the body **only**: the YAML front matter (including the skill's
 * `name` and `description`) is composed by the operator when it renders the
 * file into the workstation, so a body that starts with `---` is rejected on
 * write.
 */
export interface SkillResponse {
  content: string;
  createdAt?: Date | null | undefined;
  description?: string | null | undefined;
  /** Supporting files, ordered by path. Empty when the skill is a body only. */
  files: SkillFileDto[];
  /** `null` for a skill of a platform registry — it has no row. */
  id?: string | null | undefined;
  name: string;
  updatedAt?: Date | null | undefined;
}

/** Converts `SkillResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillResponseSerializer = {
  parse(json: any, path = "$"): SkillResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "content",
        "created_at",
        "description",
        "files",
        "id",
        "name",
        "updated_at",
      ]),
      content: decodeString(json["content"], path, "content"),
      createdAt:
        json["created_at"] != null
          ? decodeDateTime(json["created_at"], path, "created_at")
          : json["created_at"],
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      files: decodeList(json["files"], path, "files", (item: any, p: string, i: number) =>
        SkillFileDtoSerializer.parse(item, decodePath(p, i))
      ),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      name: decodeString(json["name"], path, "name"),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: SkillResponse): any {
    return {
      ...extraProperties(value, [
        "content",
        "createdAt",
        "description",
        "files",
        "id",
        "name",
        "updatedAt",
      ]),
      content: value.content,
      created_at: value.createdAt,
      description: value.description,
      files: value.files.map((item: any) => SkillFileDtoSerializer.serialize(item)),
      id: value.id,
      name: value.name,
      updated_at: value.updatedAt,
    };
  },
};
