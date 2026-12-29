// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface ProduceKafkaMessageResponse {
  offset: number;
  partition: number;
  timestampMs: number;
}

/** Converts `ProduceKafkaMessageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ProduceKafkaMessageResponseSerializer = {
  parse(json: any, path = "$"): ProduceKafkaMessageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["offset", "partition", "timestamp_ms"]),
      offset: decodeInteger(json["offset"], path, "offset"),
      partition: decodeInteger(json["partition"], path, "partition"),
      timestampMs: decodeInteger(json["timestamp_ms"], path, "timestamp_ms"),
    };
  },

  serialize(value: ProduceKafkaMessageResponse): any {
    return {
      ...extraProperties(value, ["offset", "partition", "timestampMs"]),
      offset: value.offset,
      partition: value.partition,
      timestamp_ms: value.timestampMs,
    };
  },
};
