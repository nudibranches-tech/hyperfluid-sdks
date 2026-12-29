// this file is @generated
import { decodeString } from "../decode.js";

export const FlinkSavepointTriggerDto = {
  Manual: "manual",
  Periodic: "periodic",
  Upgrade: "upgrade",
} as const;
export type FlinkSavepointTriggerDto =
  (typeof FlinkSavepointTriggerDto)[keyof typeof FlinkSavepointTriggerDto];

/** Converts `FlinkSavepointTriggerDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSavepointTriggerDtoSerializer = {
  parse(json: any, path = "$"): FlinkSavepointTriggerDto {
    return decodeString(json, path) as FlinkSavepointTriggerDto;
  },

  serialize(value: FlinkSavepointTriggerDto | (string & {})): any {
    return value;
  },
};
