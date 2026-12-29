// this file is @generated
import { decodeString } from "../decode.js";
/** Where a read starts. */
export const KafkaReadFrom = {
  Earliest: "earliest",
  Latest: "latest",
  Offset: "offset",
  Timestamp: "timestamp",
} as const;
export type KafkaReadFrom = (typeof KafkaReadFrom)[keyof typeof KafkaReadFrom];

/** Converts `KafkaReadFrom` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaReadFromSerializer = {
  parse(json: any, path = "$"): KafkaReadFrom {
    return decodeString(json, path) as KafkaReadFrom;
  },

  serialize(value: KafkaReadFrom | (string & {})): any {
    return value;
  },
};
