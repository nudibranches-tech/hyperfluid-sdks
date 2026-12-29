// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSessionActivityDto = {
  Working: "working",
  Waiting: "waiting",
  Background: "background",
  Idle: "idle",
} as const;
export type CodeSessionActivityDto =
  (typeof CodeSessionActivityDto)[keyof typeof CodeSessionActivityDto];

/** Converts `CodeSessionActivityDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionActivityDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionActivityDto {
    return decodeString(json, path) as CodeSessionActivityDto;
  },

  serialize(value: CodeSessionActivityDto | (string & {})): any {
    return value;
  },
};
