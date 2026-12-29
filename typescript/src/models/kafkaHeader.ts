// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type KafkaPayload, KafkaPayloadSerializer } from "./kafkaPayload.js";

export interface KafkaHeader {
  key: string;
  value: KafkaPayload;
}

/** Converts `KafkaHeader` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHeaderSerializer = {
  parse(json: any, path = "$"): KafkaHeader {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "value"]),
      key: decodeString(json["key"], path, "key"),
      value: KafkaPayloadSerializer.parse(json["value"], decodePath(path, "value")),
    };
  },

  serialize(value: KafkaHeader): any {
    return {
      ...extraProperties(value, ["key", "value"]),
      key: value.key,
      value: KafkaPayloadSerializer.serialize(value.value),
    };
  },
};
