// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSessionPhaseDto = {
  Pending: "pending",
  Provisioning: "provisioning",
  Ready: "ready",
  Suspended: "suspended",
  Failed: "failed",
  Terminating: "terminating",
} as const;
export type CodeSessionPhaseDto =
  (typeof CodeSessionPhaseDto)[keyof typeof CodeSessionPhaseDto];

/** Converts `CodeSessionPhaseDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionPhaseDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionPhaseDto {
    return decodeString(json, path) as CodeSessionPhaseDto;
  },

  serialize(value: CodeSessionPhaseDto | (string & {})): any {
    return value;
  },
};
