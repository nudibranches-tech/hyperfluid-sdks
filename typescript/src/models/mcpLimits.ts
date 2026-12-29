// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Limits an entry or a server declares. An absent field is inherited. */
export interface McpLimits {
  argumentBytes?: number | null | undefined;
  callDurationSeconds?: number | null | undefined;
  inFlightPerKey?: number | null | undefined;
  inFlightPerOrganization?: number | null | undefined;
  /** Calls in flight on this server for one organization. */
  inFlightPerServer?: number | null | undefined;
  resultBytes?: number | null | undefined;
}

/** Converts `McpLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpLimitsSerializer = {
  parse(json: any, path = "$"): McpLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "argumentBytes",
        "callDurationSeconds",
        "inFlightPerKey",
        "inFlightPerOrganization",
        "inFlightPerServer",
        "resultBytes",
      ]),
      argumentBytes:
        json["argumentBytes"] != null
          ? decodeInteger(json["argumentBytes"], path, "argumentBytes")
          : json["argumentBytes"],
      callDurationSeconds:
        json["callDurationSeconds"] != null
          ? decodeInteger(json["callDurationSeconds"], path, "callDurationSeconds")
          : json["callDurationSeconds"],
      inFlightPerKey:
        json["inFlightPerKey"] != null
          ? decodeInteger(json["inFlightPerKey"], path, "inFlightPerKey")
          : json["inFlightPerKey"],
      inFlightPerOrganization:
        json["inFlightPerOrganization"] != null
          ? decodeInteger(
              json["inFlightPerOrganization"],
              path,
              "inFlightPerOrganization"
            )
          : json["inFlightPerOrganization"],
      inFlightPerServer:
        json["inFlightPerServer"] != null
          ? decodeInteger(json["inFlightPerServer"], path, "inFlightPerServer")
          : json["inFlightPerServer"],
      resultBytes:
        json["resultBytes"] != null
          ? decodeInteger(json["resultBytes"], path, "resultBytes")
          : json["resultBytes"],
    };
  },

  serialize(value: McpLimits): any {
    return {
      ...extraProperties(value, [
        "argumentBytes",
        "callDurationSeconds",
        "inFlightPerKey",
        "inFlightPerOrganization",
        "inFlightPerServer",
        "resultBytes",
      ]),
      argumentBytes: value.argumentBytes,
      callDurationSeconds: value.callDurationSeconds,
      inFlightPerKey: value.inFlightPerKey,
      inFlightPerOrganization: value.inFlightPerOrganization,
      inFlightPerServer: value.inFlightPerServer,
      resultBytes: value.resultBytes,
    };
  },
};
