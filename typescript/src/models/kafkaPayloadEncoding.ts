// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaPayloadEncoding = {
  Utf8: "utf8",
  Json: "json",
  Avro: "avro",
  Protobuf: "protobuf",
  JsonSchema: "json_schema",
  Base64: "base64",
  Null: "null",
} as const;
export type KafkaPayloadEncoding =
  (typeof KafkaPayloadEncoding)[keyof typeof KafkaPayloadEncoding];

/** Converts `KafkaPayloadEncoding` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaPayloadEncodingSerializer = {
  parse(json: any, path = "$"): KafkaPayloadEncoding {
    return decodeString(json, path) as KafkaPayloadEncoding;
  },

  serialize(value: KafkaPayloadEncoding | (string & {})): any {
    return value;
  },
};
