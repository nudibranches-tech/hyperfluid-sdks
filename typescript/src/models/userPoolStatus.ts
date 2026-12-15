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

export interface UserPoolStatus {
  conditions?: { [key: string]: unknown }[] | undefined;
  /** The host the pool is served on, allocated once and never recomputed. */
  host?: string | null | undefined;
  issuer?: string | null | undefined;
  observedGeneration?: number | null | undefined;
  phase?: (UserPoolPhase | (string & {})) | null | undefined;
  /** The facade's id for the pool, stable for its whole life. */
  poolId?: string | null | undefined;
  /**
   * Codes of the security rules the operator applied to the spec
   * (`Restriction::code`), for the console to explain.
   */
  restrictions?: string[] | undefined;
  /**
   * The pool's client in the organization's realm, deleted once the staff
   * connection leaves the spec.
   */
  staffClient?: string | null | undefined;
}

/** Converts `UserPoolStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const UserPoolStatusSerializer = {
  parse(json: any, path = "$"): UserPoolStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "conditions",
        "host",
        "issuer",
        "observedGeneration",
        "phase",
        "poolId",
        "restrictions",
        "staffClient",
      ]),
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
      host:
        json["host"] != null ? decodeString(json["host"], path, "host") : json["host"],
      issuer:
        json["issuer"] != null
          ? decodeString(json["issuer"], path, "issuer")
          : json["issuer"],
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
      restrictions:
        json["restrictions"] != null
          ? decodeList(
              json["restrictions"],
              path,
              "restrictions",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      staffClient:
        json["staffClient"] != null
          ? decodeString(json["staffClient"], path, "staffClient")
          : json["staffClient"],
    };
  },

  serialize(value: UserPoolStatus): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "host",
        "issuer",
        "observedGeneration",
        "phase",
        "poolId",
        "restrictions",
        "staffClient",
      ]),
      conditions: value.conditions,
      host: value.host,
      issuer: value.issuer,
      observedGeneration: value.observedGeneration,
      phase:
        value.phase != null
          ? UserPoolPhaseSerializer.serialize(value.phase)
          : value.phase,
      poolId: value.poolId,
      restrictions: value.restrictions,
      staffClient: value.staffClient,
    };
  },
};
