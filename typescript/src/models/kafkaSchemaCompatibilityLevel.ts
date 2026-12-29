// this file is @generated
import { decodeString } from "../decode.js";

export const KafkaSchemaCompatibilityLevel = {
  Backward: "BACKWARD",
  BackwardTransitive: "BACKWARD_TRANSITIVE",
  Forward: "FORWARD",
  ForwardTransitive: "FORWARD_TRANSITIVE",
  Full: "FULL",
  FullTransitive: "FULL_TRANSITIVE",
  None: "NONE",
} as const;
export type KafkaSchemaCompatibilityLevel =
  (typeof KafkaSchemaCompatibilityLevel)[keyof typeof KafkaSchemaCompatibilityLevel];

/** Converts `KafkaSchemaCompatibilityLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaSchemaCompatibilityLevelSerializer = {
  parse(json: any, path = "$"): KafkaSchemaCompatibilityLevel {
    return decodeString(json, path) as KafkaSchemaCompatibilityLevel;
  },

  serialize(value: KafkaSchemaCompatibilityLevel | (string & {})): any {
    return value;
  },
};
