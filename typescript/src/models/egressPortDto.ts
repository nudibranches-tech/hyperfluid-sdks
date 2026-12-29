// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type EgressProtocolDto,
  EgressProtocolDtoSerializer,
} from "./egressProtocolDto.js";

export interface EgressPortDto {
  endPort?: number | null | undefined;
  port: number;
  protocol: EgressProtocolDto;
}

/** Converts `EgressPortDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressPortDtoSerializer = {
  parse(json: any, path = "$"): EgressPortDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end_port", "port", "protocol"]),
      endPort:
        json["end_port"] != null
          ? decodeInteger(json["end_port"], path, "end_port")
          : json["end_port"],
      port: decodeInteger(json["port"], path, "port"),
      protocol: EgressProtocolDtoSerializer.parse(
        json["protocol"],
        decodePath(path, "protocol")
      ),
    };
  },

  serialize(value: EgressPortDto): any {
    return {
      ...extraProperties(value, ["endPort", "port", "protocol"]),
      end_port: value.endPort,
      port: value.port,
      protocol: EgressProtocolDtoSerializer.serialize(value.protocol),
    };
  },
};
