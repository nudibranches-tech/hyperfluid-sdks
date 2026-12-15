// this file is @generated
import { decodeString } from "../decode.js";
/** Why a run failed, as a code the console translates and a plain sentence. */
export const RunErrorCode = {
  WorkstationUnavailable: "workstation_unavailable",
  NoRoom: "no_room",
  OwnerLostAccess: "owner_lost_access",
  TurnFailed: "turn_failed",
  Timeout: "timeout",
  NoPush: "no_push",
  ModelAuthFailed: "model_auth_failed",
  BuilderReplaced: "builder_replaced",
  ModelProviderUnsupported: "model_provider_unsupported",
} as const;
export type RunErrorCode = (typeof RunErrorCode)[keyof typeof RunErrorCode];

/** Converts `RunErrorCode` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunErrorCodeSerializer = {
  parse(json: any, path = "$"): RunErrorCode {
    return decodeString(json, path) as RunErrorCode;
  },

  serialize(value: RunErrorCode | (string & {})): any {
    return value;
  },
};
