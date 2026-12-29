// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** The limits that apply, every field set. */
export interface McpEffectiveLimits {
  argumentBytes: number;
  callDurationSeconds: number;
  inFlightPerKey: number;
  inFlightPerOrganization: number;
  /** Calls at once on this server for one organization. */
  inFlightPerServer: number;
  resultBytes: number;
}

/** Converts `McpEffectiveLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const McpEffectiveLimitsSerializer = {
  parse(json: any, path = "$"): McpEffectiveLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "argument_bytes",
        "call_duration_seconds",
        "in_flight_per_key",
        "in_flight_per_organization",
        "in_flight_per_server",
        "result_bytes",
      ]),
      argumentBytes: decodeInteger(json["argument_bytes"], path, "argument_bytes"),
      callDurationSeconds: decodeInteger(
        json["call_duration_seconds"],
        path,
        "call_duration_seconds"
      ),
      inFlightPerKey: decodeInteger(json["in_flight_per_key"], path, "in_flight_per_key"),
      inFlightPerOrganization: decodeInteger(
        json["in_flight_per_organization"],
        path,
        "in_flight_per_organization"
      ),
      inFlightPerServer: decodeInteger(
        json["in_flight_per_server"],
        path,
        "in_flight_per_server"
      ),
      resultBytes: decodeInteger(json["result_bytes"], path, "result_bytes"),
    };
  },

  serialize(value: McpEffectiveLimits): any {
    return {
      ...extraProperties(value, [
        "argumentBytes",
        "callDurationSeconds",
        "inFlightPerKey",
        "inFlightPerOrganization",
        "inFlightPerServer",
        "resultBytes",
      ]),
      argument_bytes: value.argumentBytes,
      call_duration_seconds: value.callDurationSeconds,
      in_flight_per_key: value.inFlightPerKey,
      in_flight_per_organization: value.inFlightPerOrganization,
      in_flight_per_server: value.inFlightPerServer,
      result_bytes: value.resultBytes,
    };
  },
};
