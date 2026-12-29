// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The lifecycle of a client or an access row, as the platform reports it. `deleting` is also set
 * as soon as a user deletes it.
 */
export const KafkaHfPhase = {
  Pending: "pending",
  Ready: "ready",
  Failed: "failed",
  Deleting: "deleting",
} as const;
export type KafkaHfPhase = (typeof KafkaHfPhase)[keyof typeof KafkaHfPhase];

/** Converts `KafkaHfPhase` values from (`parse`) and to (`serialize`) their JSON form. */
export const KafkaHfPhaseSerializer = {
  parse(json: any, path = "$"): KafkaHfPhase {
    return decodeString(json, path) as KafkaHfPhase;
  },

  serialize(value: KafkaHfPhase | (string & {})): any {
    return value;
  },
};
