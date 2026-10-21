// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A `(port, protocol)` pair a link opens on its target. `protocol` is the L4
 * protocol spelled as Kubernetes does — `TCP`, `UDP`, or `SCTP`.
 */
export interface ServiceLinkPort {
  port: number;
  protocol: string;
}

/** Converts `ServiceLinkPort` values from (`parse`) and to (`serialize`) their JSON form. */
export const ServiceLinkPortSerializer = {
  parse(json: any, path = "$"): ServiceLinkPort {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["port", "protocol"]),
      port: decodeInteger(json["port"], path, "port"),
      protocol: decodeString(json["protocol"], path, "protocol"),
    };
  },

  serialize(value: ServiceLinkPort): any {
    return {
      ...extraProperties(value, ["port", "protocol"]),
      port: value.port,
      protocol: value.protocol,
    };
  },
};
