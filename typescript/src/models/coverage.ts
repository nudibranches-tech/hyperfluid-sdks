// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * "Examples passing p / n": how many Examples the latest evidence at the Spec version (the
 * version's Build tests and the Staging checks) passes, fails, or never ran; beside it, the
 * Rules no Example exercises and no hook enforces, and the Access entries nothing enforces.
 */
export interface Coverage {
  accessNotEnforced: number;
  examples: number;
  failing: number;
  notTested: number;
  passing: number;
  rulesNotCovered: number;
}

/** Converts `Coverage` values from (`parse`) and to (`serialize`) their JSON form. */
export const CoverageSerializer = {
  parse(json: any, path = "$"): Coverage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access_not_enforced",
        "examples",
        "failing",
        "not_tested",
        "passing",
        "rules_not_covered",
      ]),
      accessNotEnforced: decodeInteger(
        json["access_not_enforced"],
        path,
        "access_not_enforced"
      ),
      examples: decodeInteger(json["examples"], path, "examples"),
      failing: decodeInteger(json["failing"], path, "failing"),
      notTested: decodeInteger(json["not_tested"], path, "not_tested"),
      passing: decodeInteger(json["passing"], path, "passing"),
      rulesNotCovered: decodeInteger(
        json["rules_not_covered"],
        path,
        "rules_not_covered"
      ),
    };
  },

  serialize(value: Coverage): any {
    return {
      ...extraProperties(value, [
        "accessNotEnforced",
        "examples",
        "failing",
        "notTested",
        "passing",
        "rulesNotCovered",
      ]),
      access_not_enforced: value.accessNotEnforced,
      examples: value.examples,
      failing: value.failing,
      not_tested: value.notTested,
      passing: value.passing,
      rules_not_covered: value.rulesNotCovered,
    };
  },
};
