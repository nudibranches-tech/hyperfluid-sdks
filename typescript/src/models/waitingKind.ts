// this file is @generated
import { decodeString } from "../decode.js";
/** Why no runner took a Build's image job yet, read from the forge's runners (`ForgejoRunner`). */
export const WaitingKind = {
  NoRunner: "no_runner",
  RunnerUnschedulable: "runner_unschedulable",
  RunnerOffline: "runner_offline",
  Queued: "queued",
  Unknown: "unknown",
} as const;
export type WaitingKind = (typeof WaitingKind)[keyof typeof WaitingKind];

/** Converts `WaitingKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const WaitingKindSerializer = {
  parse(json: any, path = "$"): WaitingKind {
    return decodeString(json, path) as WaitingKind;
  },

  serialize(value: WaitingKind | (string & {})): any {
    return value;
  },
};
