// this file is @generated
import { decodeString } from "../decode.js";
/** What a matching rule does, from the mildest to the most disruptive. */
export const CveAction = {
  Alert: "alert",
  BlockDeploy: "block_deploy",
  CutEgress: "cut_egress",
  CutIngress: "cut_ingress",
  Isolate: "isolate",
  Stop: "stop",
} as const;
export type CveAction = (typeof CveAction)[keyof typeof CveAction];

/** Converts `CveAction` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveActionSerializer = {
  parse(json: any, path = "$"): CveAction {
    return decodeString(json, path) as CveAction;
  },

  serialize(value: CveAction | (string & {})): any {
    return value;
  },
};
