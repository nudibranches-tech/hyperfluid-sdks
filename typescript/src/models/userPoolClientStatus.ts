// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type UserPoolPhase, UserPoolPhaseSerializer } from "./userPoolPhase.js";

export interface UserPoolClientStatus {
  clientId?: string | null | undefined;
  conditions?: { [key: string]: unknown }[] | undefined;
  observedGeneration?: number | null | undefined;
  phase?: (UserPoolPhase | (string & {})) | null | undefined;
  /**
   * Facade id of the pool `client_id` is registered in. A client whose
   * `poolRef` moved is unregistered from this pool first.
   */
  poolId?: string | null | undefined;
  /**
   * Secret in the same namespace holding `client_id`, `client_secret` and
   * `issuer` (Confidential and Machine only).
   */
  secretName?: string | null | undefined;
  /** The `ROTATE_SECRET_ANNOTATION` value the current secret answers. */
  secretRotation?: string | null | undefined;
}

/** Converts `UserPoolClientStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolClientStatusSerializer = {
  parse(json: any, path = "$"): UserPoolClientStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clientId",
        "conditions",
        "observedGeneration",
        "phase",
        "poolId",
        "secretName",
        "secretRotation",
      ]),
      clientId:
        json["clientId"] != null
          ? decodeString(json["clientId"], path, "clientId")
          : json["clientId"],
      conditions:
        json["conditions"] != null
          ? decodeList(
              json["conditions"],
              path,
              "conditions",
              (item: any, p: string, i: number) =>
                decodeMap(item, p, i, (entry: any) => entry)
            )
          : undefined,
      observedGeneration:
        json["observedGeneration"] != null
          ? decodeInteger(json["observedGeneration"], path, "observedGeneration")
          : json["observedGeneration"],
      phase:
        json["phase"] != null
          ? UserPoolPhaseSerializer.parse(json["phase"], decodePath(path, "phase"))
          : json["phase"],
      poolId:
        json["poolId"] != null
          ? decodeString(json["poolId"], path, "poolId")
          : json["poolId"],
      secretName:
        json["secretName"] != null
          ? decodeString(json["secretName"], path, "secretName")
          : json["secretName"],
      secretRotation:
        json["secretRotation"] != null
          ? decodeString(json["secretRotation"], path, "secretRotation")
          : json["secretRotation"],
    };
  },

  serialize(value: UserPoolClientStatus): any {
    return {
      ...extraProperties(value, [
        "clientId",
        "conditions",
        "observedGeneration",
        "phase",
        "poolId",
        "secretName",
        "secretRotation",
      ]),
      clientId: value.clientId,
      conditions: value.conditions,
      observedGeneration: value.observedGeneration,
      phase:
        value.phase != null
          ? UserPoolPhaseSerializer.serialize(value.phase)
          : value.phase,
      poolId: value.poolId,
      secretName: value.secretName,
      secretRotation: value.secretRotation,
    };
  },
};
