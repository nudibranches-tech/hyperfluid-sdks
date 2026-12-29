// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaValueEncoding = {
  Utf8: "utf8",
  Json: "json",
  Base64: "base64",
} as const;
export type KafkaValueEncoding =
  (typeof KafkaValueEncoding)[keyof typeof KafkaValueEncoding];

/** Converts `KafkaValueEncoding` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaValueEncodingSerializer = {
  parse(json: any, path = "$"): KafkaValueEncoding {
    return decodeString(json, path) as KafkaValueEncoding;
  },

  serialize(value: KafkaValueEncoding | (string & {})): any {
    return value;
  },
};
