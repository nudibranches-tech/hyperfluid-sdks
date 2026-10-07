// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import {
  type SkillRegistryScopeDto,
  SkillRegistryScopeDtoSerializer,
} from "./skillRegistryScopeDto.js";
/** One catalog row: everything the picker needs, no skill bodies. */
export interface SkillRegistryCatalogEntry {
  autoAttach: boolean;
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /** Whether the registry ships a `REGISTRY.md`. */
  hasRootDoc: boolean;
  /** `null` for a platform registry. */
  id?: string | null | undefined;
  /** The value to put in a workstation's `skill_registries[].name`. */
  name: string;
  readOnly: boolean;
  revision: number;
  scope: SkillRegistryScopeDto;
  skillCount: number;
  updatedAt?: Date | null | undefined;
}

/** Converts `SkillRegistryCatalogEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillRegistryCatalogEntrySerializer = {
  parse(json: any): SkillRegistryCatalogEntry {
    return {
      ...extraProperties(json, [
        "auto_attach",
        "description",
        "display_name",
        "has_root_doc",
        "id",
        "name",
        "read_only",
        "revision",
        "scope",
        "skill_count",
        "updated_at",
      ]),
      autoAttach: json["auto_attach"],
      description: json["description"],
      displayName: json["display_name"],
      hasRootDoc: json["has_root_doc"],
      id: json["id"],
      name: json["name"],
      readOnly: json["read_only"],
      revision: json["revision"],
      scope: SkillRegistryScopeDtoSerializer.parse(json["scope"]),
      skillCount: json["skill_count"],
      updatedAt:
        json["updated_at"] != null
          ? parseDateTime(json["updated_at"])
          : json["updated_at"],
    };
  },

  serialize(value: SkillRegistryCatalogEntry): any {
    return {
      ...extraProperties(value, [
        "autoAttach",
        "description",
        "displayName",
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
