// this file is @generated
import { extraProperties } from "../json.js";
import {
  type SkillRegistryScopeDto,
  SkillRegistryScopeDtoSerializer,
} from "./skillRegistryScopeDto.js";
/**
 * A registry a workstation attaches, by name + scope. The wire field on
 * `DevWorkstation.spec` is snake_case `skill_registries`; this is one element
 * of it.
 */
export interface SkillRegistryRefDto {
  /**
   * Registry name (the CR name, and the directory it is mounted at inside the
   * pod: `/run/skills/<name>`).
   */
  name: string;
  scope?: SkillRegistryScopeDto | undefined;
}

/** Converts `SkillRegistryRefDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillRegistryRefDtoSerializer = {
  parse(json: any): SkillRegistryRefDto {
    return {
      ...extraProperties(json, ["name", "scope"]),
      name: json["name"],
      scope:
        json["scope"] != null
          ? SkillRegistryScopeDtoSerializer.parse(json["scope"])
          : undefined,
    };
  },

  serialize(value: SkillRegistryRefDto): any {
    return {
      ...extraProperties(value, ["name", "scope"]),
      name: value.name,
      scope:
        value.scope != null
          ? SkillRegistryScopeDtoSerializer.serialize(value.scope)
          : undefined,
    };
  },
};
