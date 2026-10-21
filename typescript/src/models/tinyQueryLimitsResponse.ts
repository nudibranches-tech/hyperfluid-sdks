// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Timeout range the execute endpoint accepts, in seconds. */
export interface TinyQueryLimitsResponse {
  defaultTimeoutSeconds: number;
  maxTimeoutSeconds: number;
  minTimeoutSeconds: number;
}

/** Converts `TinyQueryLimitsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const TinyQueryLimitsResponseSerializer = {
  parse(json: any, path = "$"): TinyQueryLimitsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "default_timeout_seconds",
        "max_timeout_seconds",
        "min_timeout_seconds",
      ]),
      defaultTimeoutSeconds: decodeInteger(
        json["default_timeout_seconds"],
        path,
        "default_timeout_seconds"
      ),
      maxTimeoutSeconds: decodeInteger(
        json["max_timeout_seconds"],
        path,
        "max_timeout_seconds"
      ),
      minTimeoutSeconds: decodeInteger(
        json["min_timeout_seconds"],
        path,
        "min_timeout_seconds"
      ),
    };
  },

  serialize(value: TinyQueryLimitsResponse): any {
    return {
      ...extraProperties(value, [
        "defaultTimeoutSeconds",
        "maxTimeoutSeconds",
        "minTimeoutSeconds",
      ]),
      default_timeout_seconds: value.defaultTimeoutSeconds,
      max_timeout_seconds: value.maxTimeoutSeconds,
      min_timeout_seconds: value.minTimeoutSeconds,
    };
  },
};
