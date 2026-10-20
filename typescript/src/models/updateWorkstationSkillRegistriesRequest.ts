// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): UpdateWorkstationSkillRegistriesRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["skill_registries"]),
      skillRegistries: decodeList(
        json["skill_registries"],
        path,
        "skill_registries",
        (item: any, p: string, i: number) =>
          SkillRegistryRefDtoSerializer.parse(item, decodePath(p, i))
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
