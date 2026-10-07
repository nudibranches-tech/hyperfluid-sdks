// this file is @generated
import { extraProperties } from "../json.js";
import {
  type SkillRegistryRefDto,
  SkillRegistryRefDtoSerializer,
} from "./skillRegistryRefDto.js";
/** A workstation's attached registries, as read back from its CR. */
export interface WorkstationSkillRegistriesResponse {
  skillRegistries: SkillRegistryRefDto[];
}

/** Converts `WorkstationSkillRegistriesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationSkillRegistriesResponseSerializer = {
  parse(json: any): WorkstationSkillRegistriesResponse {
    return {
      ...extraProperties(json, ["skill_registries"]),
      skillRegistries: json["skill_registries"].map((item: any) =>
        SkillRegistryRefDtoSerializer.parse(item)
      ),
    };
  },

  serialize(value: WorkstationSkillRegistriesResponse): any {
    return {
      ...extraProperties(value, ["skillRegistries"]),
      skill_registries: value.skillRegistries.map((item: any) =>
        SkillRegistryRefDtoSerializer.serialize(item)
      ),
    };
  },
};
