// this file is @generated
import { decodeString } from "../decode.js";

export const TraceKind = {
  Entrypoint: "entrypoint",
  Propagation: "propagation",
  Sink: "sink",
} as const;
export type TraceKind = (typeof TraceKind)[keyof typeof TraceKind];

/** Converts `TraceKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const TraceKindSerializer = {
  parse(json: any, path = "$"): TraceKind {
    return decodeString(json, path) as TraceKind;
  },

  serialize(value: TraceKind | (string & {})): any {
    return value;
  },
};
