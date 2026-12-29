// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The accepted refresh request: `status.dagsRefresh.requestedAt` carries this same value once the
 * refresh has started.
 */
export interface RefreshAirflowDagsResponse {
  requestedAt: string;
}

/** Converts `RefreshAirflowDagsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshAirflowDagsResponseSerializer = {
  parse(json: any, path = "$"): RefreshAirflowDagsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["requested_at"]),
      requestedAt: decodeString(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: RefreshAirflowDagsResponse): any {
    return {
      ...extraProperties(value, ["requestedAt"]),
      requested_at: value.requestedAt,
    };
  },
};
