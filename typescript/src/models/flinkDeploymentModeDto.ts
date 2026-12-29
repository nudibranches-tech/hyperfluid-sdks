// this file is @generated
import { decodeString } from "../decode.js";
/** `application` runs one job; `session` is a cluster that takes SQL. */
export const FlinkDeploymentModeDto = {
  Application: "application",
  Session: "session",
} as const;
export type FlinkDeploymentModeDto =
  (typeof FlinkDeploymentModeDto)[keyof typeof FlinkDeploymentModeDto];

/** Converts `FlinkDeploymentModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkDeploymentModeDtoSerializer = {
  parse(json: any, path = "$"): FlinkDeploymentModeDto {
    return decodeString(json, path) as FlinkDeploymentModeDto;
  },

  serialize(value: FlinkDeploymentModeDto | (string & {})): any {
    return value;
  },
};
