// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type NetworkProtocol, NetworkProtocolSerializer } from "./networkProtocol.js";

export interface LinkPort {
  port: number;
  protocol: NetworkProtocol | (string & {});
}

/** Converts `LinkPort` values from (`parse`) and to (`serialize`) their JSON form. */
export const LinkPortSerializer = {
  parse(json: any, path = "$"): LinkPort {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["port", "protocol"]),
      port: decodeInteger(json["port"], path, "port"),
      protocol: NetworkProtocolSerializer.parse(
        json["protocol"],
        decodePath(path, "protocol")
      ),
    };
  },

  serialize(value: LinkPort): any {
    return {
      ...extraProperties(value, ["port", "protocol"]),
      port: value.port,
      protocol: NetworkProtocolSerializer.serialize(value.protocol),
    };
  },
};
