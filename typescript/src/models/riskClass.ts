// this file is @generated
import { decodeString } from "../decode.js";
/**
 * What a finding lets an attacker do, derived from its CWE, CVSS vector and
 * text — never stored, so a better classifier applies to every stored finding.
 */
export const RiskClass = {
  Rce: "rce",
  NetworkReachable: "network_reachable",
  KnownExploited: "known_exploited",
  PrivilegeEscalation: "privilege_escalation",
} as const;
export type RiskClass = (typeof RiskClass)[keyof typeof RiskClass];

/** Converts `RiskClass` values from (`parse`) and to (`serialize`) their JSON form. */
export const RiskClassSerializer = {
  parse(json: any, path = "$"): RiskClass {
    return decodeString(json, path) as RiskClass;
  },

  serialize(value: RiskClass | (string & {})): any {
    return value;
  },
};
