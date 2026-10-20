// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): WorkstationSkillRegistriesResponse {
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

  serialize(value: WorkstationSkillRegistriesResponse): any {
    return {
      ...extraProperties(value, ["skillRegistries"]),
      skill_registries: value.skillRegistries.map((item: any) =>
        SkillRegistryRefDtoSerializer.serialize(item)
      ),
    };
  },
};
