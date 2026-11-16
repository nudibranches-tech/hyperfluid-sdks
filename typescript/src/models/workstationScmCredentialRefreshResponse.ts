// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject } from "../decode.js";

export interface WorkstationScmCredentialRefreshResponse {
  requestedAt: Date;
}

/** Converts `WorkstationScmCredentialRefreshResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkstationScmCredentialRefreshResponseSerializer = {
  parse(json: any, path = "$"): WorkstationScmCredentialRefreshResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["requested_at"]),
      requestedAt: decodeDateTime(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: WorkstationScmCredentialRefreshResponse): any {
    return {
      ...extraProperties(value, ["requestedAt"]),
      requested_at: value.requestedAt,
    };
  },
};
