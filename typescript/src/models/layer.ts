// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What an approval covers (ADR-0060 D7): the Spec layers bind to the hash of the items a Change
 * touches in a node, `code` to the commit, `plan` to the Plan's hash.
 */
export const Layer = {
  Functional: "functional",
  Technical: "technical",
  Infra: "infra",
  Code: "code",
  Plan: "plan",
} as const;
export type Layer = (typeof Layer)[keyof typeof Layer];

/** Converts `Layer` values from (`parse`) and to (`serialize`) their JSON form. */
export const LayerSerializer = {
  parse(json: any, path = "$"): Layer {
    return decodeString(json, path) as Layer;
  },

  serialize(value: Layer | (string & {})): any {
    return value;
  },
};
