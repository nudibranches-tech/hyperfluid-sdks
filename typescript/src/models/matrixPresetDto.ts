// this file is @generated
import { decodeString } from "../decode.js";
/**
 * `tchap` (hosts derived from the MXID; decrypted messages stay in the cluster
 * unless `allow_external_inference`) or `generic` (any homeserver: `homeserver_url`
 * and an allowlist are required).
 */
export const MatrixPresetDto = {
  Tchap: "tchap",
  Generic: "generic",
} as const;
export type MatrixPresetDto = (typeof MatrixPresetDto)[keyof typeof MatrixPresetDto];

/** Converts `MatrixPresetDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixPresetDtoSerializer = {
  parse(json: any, path = "$"): MatrixPresetDto {
    return decodeString(json, path) as MatrixPresetDto;
  },

  serialize(value: MatrixPresetDto | (string & {})): any {
    return value;
  },
};
