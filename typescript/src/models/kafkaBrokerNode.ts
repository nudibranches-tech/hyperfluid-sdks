// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface KafkaBrokerNode {
  host: string;
  id: number;
  port: number;
  rack?: string | null | undefined;
}

/** Converts `KafkaBrokerNode` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaBrokerNodeSerializer = {
  parse(json: any, path = "$"): KafkaBrokerNode {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["host", "id", "port", "rack"]),
      host: decodeString(json["host"], path, "host"),
      id: decodeInteger(json["id"], path, "id"),
      port: decodeInteger(json["port"], path, "port"),
      rack:
        json["rack"] != null ? decodeString(json["rack"], path, "rack") : json["rack"],
    };
  },

  serialize(value: KafkaBrokerNode): any {
    return {
      ...extraProperties(value, ["host", "id", "port", "rack"]),
      host: value.host,
      id: value.id,
      port: value.port,
      rack: value.rack,
    };
  },
};
