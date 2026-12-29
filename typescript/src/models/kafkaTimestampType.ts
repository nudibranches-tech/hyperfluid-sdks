// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaTimestampType = {
  CreateTime: "create_time",
  LogAppendTime: "log_append_time",
} as const;
export type KafkaTimestampType =
  (typeof KafkaTimestampType)[keyof typeof KafkaTimestampType];

/** Converts `KafkaTimestampType` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTimestampTypeSerializer = {
  parse(json: any, path = "$"): KafkaTimestampType {
    return decodeString(json, path) as KafkaTimestampType;
  },

  serialize(value: KafkaTimestampType | (string & {})): any {
    return value;
  },
};
