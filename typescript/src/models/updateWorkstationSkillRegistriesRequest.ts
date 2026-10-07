// this file is @generated
import { extraProperties } from "../json.js";
import {
  type SkillRegistryRefDto,
  SkillRegistryRefDtoSerializer,
} from "./skillRegistryRefDto.js";
/** Replace a workstation's attached registries. */
export interface UpdateWorkstationSkillRegistriesRequest {
  /**
   * The complete new list — this is a replace, not a merge, so an empty list
   * detaches everything. Capped at
   * `MAX_SKILL_REGISTRIES_PER_WORKSTATION`.
   */
  skillRegistries: SkillRegistryRefDto[];
}

/** Converts `UpdateWorkstationSkillRegistriesRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateWorkstationSkillRegistriesRequestSerializer = {
  parse(json: any): UpdateWorkstationSkillRegistriesRequest {
    return {
      ...extraProperties(json, ["skill_registries"]),
      skillRegistries: json["skill_registries"].map((item: any) =>
        SkillRegistryRefDtoSerializer.parse(item)
      ),
    };
  },

  serialize(value: UpdateWorkstationSkillRegistriesRequest): any {
    return {
      ...extraProperties(value, ["skillRegistries"]),
      skill_registries: value.skillRegistries.map((item: any) =>
        SkillRegistryRefDtoSerializer.serialize(item)
      ),
    };
  },
};
