// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One port a destination is reachable on. */
export interface ExternalDestinationPortResponse {
  port: number;
  /** Always `TCP`. */
  protocol: string;
}

/** Converts `ExternalDestinationPortResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalDestinationPortResponseSerializer = {
  parse(json: any, path = "$"): ExternalDestinationPortResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["port", "protocol"]),
      port: decodeInteger(json["port"], path, "port"),
      protocol: decodeString(json["protocol"], path, "protocol"),
    };
  },

  serialize(value: ExternalDestinationPortResponse): any {
    return {
      ...extraProperties(value, ["port", "protocol"]),
      port: value.port,
      protocol: value.protocol,
    };
  },
};
