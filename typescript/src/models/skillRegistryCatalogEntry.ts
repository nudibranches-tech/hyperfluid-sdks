// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SkillRegistryScopeDto,
  SkillRegistryScopeDtoSerializer,
} from "./skillRegistryScopeDto.js";
/** One catalog row: everything the picker needs, no skill bodies. */
export interface SkillRegistryCatalogEntry {
  autoAttach: boolean;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /**
   * Total number of supporting files across the registry's skills (a count,
   * never content).
   */
  fileCount: number;
  /** Whether the registry ships a `REGISTRY.md`. */
  hasRootDoc: boolean;
  /** `null` for a platform registry. */
  id?: string | null | undefined;
  /** The value to put in a workstation's `skill_registries[].name`. */
  name: string;
  readOnly: boolean;
  revision: number;
  scope: SkillRegistryScopeDto | (string & {});
  skillCount: number;
  updatedAt?: Date | null | undefined;
}

/** Converts `SkillRegistryCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillRegistryCatalogEntrySerializer = {
  parse(json: any, path = "$"): SkillRegistryCatalogEntry {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "auto_attach",
        "description",
        "display_name",
        "file_count",
        "has_root_doc",
        "id",
        "name",
        "read_only",
        "revision",
        "scope",
        "skill_count",
        "updated_at",
      ]),
      autoAttach: decodeBoolean(json["auto_attach"], path, "auto_attach"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      fileCount: decodeInteger(json["file_count"], path, "file_count"),
      hasRootDoc: decodeBoolean(json["has_root_doc"], path, "has_root_doc"),
      id: json["id"] != null ? decodeString(json["id"], path, "id") : json["id"],
      name: decodeString(json["name"], path, "name"),
      readOnly: decodeBoolean(json["read_only"], path, "read_only"),
      revision: decodeInteger(json["revision"], path, "revision"),
      scope: SkillRegistryScopeDtoSerializer.parse(
        json["scope"],
        decodePath(path, "scope")
      ),
      skillCount: decodeInteger(json["skill_count"], path, "skill_count"),
      updatedAt:
        json["updated_at"] != null
          ? decodeDateTime(json["updated_at"], path, "updated_at")
          : json["updated_at"],
    };
  },

  serialize(value: SkillRegistryCatalogEntry): any {
    return {
      ...extraProperties(value, [
        "autoAttach",
        "description",
        "displayName",
        "fileCount",
        "hasRootDoc",
        "id",
        "name",
        "readOnly",
        "revision",
        "scope",
        "skillCount",
        "updatedAt",
      ]),
      auto_attach: value.autoAttach,
      description: value.description,
      display_name: value.displayName,
      file_count: value.fileCount,
      has_root_doc: value.hasRootDoc,
      id: value.id,
      name: value.name,
      read_only: value.readOnly,
      revision: value.revision,
      scope: SkillRegistryScopeDtoSerializer.serialize(value.scope),
      skill_count: value.skillCount,
      updated_at: value.updatedAt,
    };
  },
};
