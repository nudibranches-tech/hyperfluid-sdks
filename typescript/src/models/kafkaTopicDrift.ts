// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaTopicDrift = {
  InSync: "in_sync",
  Unmanaged: "unmanaged",
  MissingOnBroker: "missing_on_broker",
  Unknown: "unknown",
} as const;
export type KafkaTopicDrift = (typeof KafkaTopicDrift)[keyof typeof KafkaTopicDrift];

/** Converts `KafkaTopicDrift` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaTopicDriftSerializer = {
  parse(json: any, path = "$"): KafkaTopicDrift {
    return decodeString(json, path) as KafkaTopicDrift;
  },

  serialize(value: KafkaTopicDrift | (string & {})): any {
    return value;
  },
};
