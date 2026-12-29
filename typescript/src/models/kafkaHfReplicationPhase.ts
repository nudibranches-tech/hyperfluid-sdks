// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The phase of a replication, as the platform reports it. The row is `deleting` from the user
 * DELETE until the platform's cleanup removes it.
 */
export const KafkaHfReplicationPhase = {
  Pending: "pending",
  Running: "running",
  Failed: "failed",
  Deleting: "deleting",
} as const;
export type KafkaHfReplicationPhase =
  (typeof KafkaHfReplicationPhase)[keyof typeof KafkaHfReplicationPhase];

/** Converts `KafkaHfReplicationPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfReplicationPhaseSerializer = {
  parse(json: any, path = "$"): KafkaHfReplicationPhase {
    return decodeString(json, path) as KafkaHfReplicationPhase;
  },

  serialize(value: KafkaHfReplicationPhase | (string & {})): any {
    return value;
  },
};
