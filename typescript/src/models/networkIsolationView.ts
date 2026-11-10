// this file is @generated
import { decodeString } from "../decode.js";
/**
 * East-west posture of a harbor, surfaced to the UI so the topology page can
 * frame ServiceLinks as enforced (`strict`) or additive (`lenient`). Mirrors
 * `HarborSpec::network_isolation` on the Harbor CRD.
 */
export const NetworkIsolationView = {
  Lenient: "lenient",
  Strict: "strict",
} as const;
export type NetworkIsolationView =
  (typeof NetworkIsolationView)[keyof typeof NetworkIsolationView];

/** Converts `NetworkIsolationView` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkIsolationViewSerializer = {
  parse(json: any, path = "$"): NetworkIsolationView {
    return decodeString(json, path) as NetworkIsolationView;
  },

  serialize(value: NetworkIsolationView | (string & {})): any {
    return value;
  },
};
