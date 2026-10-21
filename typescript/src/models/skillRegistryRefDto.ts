// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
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
  parse(json: any, path = "$"): SkillRegistryRefDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "scope"]),
      name: decodeString(json["name"], path, "name"),
      scope:
        json["scope"] != null
          ? SkillRegistryScopeDtoSerializer.parse(
              json["scope"],
              decodePath(path, "scope")
            )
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
