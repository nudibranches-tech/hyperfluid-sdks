// this file is @generated
import { decodeString } from "../decode.js";
/** The schema languages, lowercase on this API (the registry's own spelling is uppercase). */
export const KafkaSchemaType = {
  Avro: "avro",
  Protobuf: "protobuf",
  Json: "json",
} as const;
export type KafkaSchemaType = (typeof KafkaSchemaType)[keyof typeof KafkaSchemaType];

/** Converts `KafkaSchemaType` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaTypeSerializer = {
  parse(json: any, path = "$"): KafkaSchemaType {
    return decodeString(json, path) as KafkaSchemaType;
  },

  serialize(value: KafkaSchemaType | (string & {})): any {
    return value;
  },
};
