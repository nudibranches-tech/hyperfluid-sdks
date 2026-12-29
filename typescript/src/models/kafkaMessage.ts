// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import { type KafkaHeader, KafkaHeaderSerializer } from "./kafkaHeader.js";
import { type KafkaPayload, KafkaPayloadSerializer } from "./kafkaPayload.js";
import {
  type KafkaTimestampType,
  KafkaTimestampTypeSerializer,
} from "./kafkaTimestampType.js";

export interface KafkaMessage {
  headers: KafkaHeader[];
  key: KafkaPayload;
  offset: number;
  partition: number;
  /** Milliseconds since the Unix epoch; `null` when the broker holds none. */
  timestampMs?: number | null | undefined;
  timestampType: KafkaTimestampType | (string & {});
  value: KafkaPayload;
}

/** Converts `KafkaMessage` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaMessageSerializer = {
  parse(json: any, path = "$"): KafkaMessage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "headers",
        "key",
        "offset",
        "partition",
        "timestamp_ms",
        "timestamp_type",
        "value",
      ]),
      headers: decodeList(
        json["headers"],
        path,
        "headers",
        (item: any, p: string, i: number) =>
          KafkaHeaderSerializer.parse(item, decodePath(p, i))
      ),
      key: KafkaPayloadSerializer.parse(json["key"], decodePath(path, "key")),
      offset: decodeInteger(json["offset"], path, "offset"),
      partition: decodeInteger(json["partition"], path, "partition"),
      timestampMs:
        json["timestamp_ms"] != null
          ? decodeInteger(json["timestamp_ms"], path, "timestamp_ms")
          : json["timestamp_ms"],
      timestampType: KafkaTimestampTypeSerializer.parse(
        json["timestamp_type"],
        decodePath(path, "timestamp_type")
      ),
      value: KafkaPayloadSerializer.parse(json["value"], decodePath(path, "value")),
    };
  },

  serialize(value: KafkaMessage): any {
    return {
      ...extraProperties(value, [
        "headers",
        "key",
        "offset",
        "partition",
        "timestampMs",
        "timestampType",
        "value",
      ]),
      headers: value.headers.map((item: any) => KafkaHeaderSerializer.serialize(item)),
      key: KafkaPayloadSerializer.serialize(value.key),
      offset: value.offset,
      partition: value.partition,
      timestamp_ms: value.timestampMs,
      timestamp_type: KafkaTimestampTypeSerializer.serialize(value.timestampType),
      value: KafkaPayloadSerializer.serialize(value.value),
    };
  },
};
