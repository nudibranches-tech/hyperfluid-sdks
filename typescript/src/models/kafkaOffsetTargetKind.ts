// this file is @generated
import { decodeString } from "../decode.js";
/** Where a reset moves the offsets to. */
export const KafkaOffsetTargetKind = {
  Earliest: "earliest",
  Latest: "latest",
  Timestamp: "timestamp",
  Offset: "offset",
} as const;
export type KafkaOffsetTargetKind =
  (typeof KafkaOffsetTargetKind)[keyof typeof KafkaOffsetTargetKind];

/** Converts `KafkaOffsetTargetKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaOffsetTargetKindSerializer = {
  parse(json: any, path = "$"): KafkaOffsetTargetKind {
    return decodeString(json, path) as KafkaOffsetTargetKind;
  },

  serialize(value: KafkaOffsetTargetKind | (string & {})): any {
    return value;
  },
};
