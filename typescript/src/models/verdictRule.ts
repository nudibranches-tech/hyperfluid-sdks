// this file is @generated
import { decodeString } from "../decode.js";
/**
 * The detector that produced a verdict. The wire names are the `rule` column
 * and what OPA reports in `agent_verdicts[<subject>].rule`.
 */
export const VerdictRule = {
  LoopingAgent: "looping_agent",
  CatalogueSweep: "catalogue_sweep",
} as const;
export type VerdictRule = (typeof VerdictRule)[keyof typeof VerdictRule];

/** Converts `VerdictRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerdictRuleSerializer = {
  parse(json: any, path = "$"): VerdictRule {
    return decodeString(json, path) as VerdictRule;
  },

  serialize(value: VerdictRule | (string & {})): any {
    return value;
  },
};
