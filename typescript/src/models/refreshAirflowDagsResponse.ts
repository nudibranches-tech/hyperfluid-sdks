// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The request the operator will answer: `status.dagsRefresh.requestedAt` of
 * the CRD read carries this same value once the run has started.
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
