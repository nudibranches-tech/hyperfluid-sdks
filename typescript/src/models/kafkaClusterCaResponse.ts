// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface KafkaClusterCaResponse {
  /** The cluster CA certificate, PEM. Clients pin it to verify the brokers. */
  pem: string;
}

/** Converts `KafkaClusterCaResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaClusterCaResponseSerializer = {
  parse(json: any, path = "$"): KafkaClusterCaResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["pem"]),
      pem: decodeString(json["pem"], path, "pem"),
    };
  },

  serialize(value: KafkaClusterCaResponse): any {
    return {
      ...extraProperties(value, ["pem"]),
      pem: value.pem,
    };
  },
};
