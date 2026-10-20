// this file is @generated
import { decodeString } from "../decode.js";
/** Visibility scope of a workstation template. */
export const WorkstationTemplateScopeDto = {
  Platform: "platform",
  Org: "org",
  User: "user",
} as const;
export type WorkstationTemplateScopeDto =
  | (typeof WorkstationTemplateScopeDto)[keyof typeof WorkstationTemplateScopeDto]
  | (string & {});

/** Converts `WorkstationTemplateScopeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationTemplateScopeDtoSerializer = {
  parse(json: any, path = "$"): WorkstationTemplateScopeDto {
    return decodeString(json, path);
  },

  serialize(value: WorkstationTemplateScopeDto): any {
    return value;
  },
};
