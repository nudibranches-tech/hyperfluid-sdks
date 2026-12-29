// this file is @generated
import { decodeString } from "../decode.js";
/** How the payloads of a read are decoded. */
export const KafkaDecodeMode = {
  Auto: "auto",
  Utf8: "utf8",
  Json: "json",
  SchemaRegistry: "schema_registry",
  Base64: "base64",
} as const;
export type KafkaDecodeMode = (typeof KafkaDecodeMode)[keyof typeof KafkaDecodeMode];

/** Converts `KafkaDecodeMode` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaDecodeModeSerializer = {
  parse(json: any, path = "$"): KafkaDecodeMode {
    return decodeString(json, path) as KafkaDecodeMode;
  },

  serialize(value: KafkaDecodeMode | (string & {})): any {
    return value;
  },
};
