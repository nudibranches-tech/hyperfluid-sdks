// this file is @generated
import { decodeString } from "../decode.js";
/** Where a registry comes from. */
export const SkillRegistryScopeDto = {
  Platform: "platform",
  Harbor: "harbor",
} as const;
export type SkillRegistryScopeDto =
  (typeof SkillRegistryScopeDto)[keyof typeof SkillRegistryScopeDto];

/** Converts `SkillRegistryScopeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const SkillRegistryScopeDtoSerializer = {
  parse(json: any, path = "$"): SkillRegistryScopeDto {
    return decodeString(json, path) as SkillRegistryScopeDto;
  },

  serialize(value: SkillRegistryScopeDto | (string & {})): any {
    return value;
  },
};
