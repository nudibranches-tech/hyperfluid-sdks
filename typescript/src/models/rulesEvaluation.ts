// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type InUseVersion, InUseVersionSerializer } from "./inUseVersion.js";
import { type NeededApproval, NeededApprovalSerializer } from "./neededApproval.js";
import { type RuleRef, RuleRefSerializer } from "./ruleRef.js";
import { type VersionFacts, VersionFactsSerializer } from "./versionFacts.js";
/**
 * What a version needs before it is put in use, and the facts it was read from. `needed` empty:
 * no approval needed.
 */
export interface RulesEvaluation {
  facts: VersionFacts;
  inUse?: InUseVersion | null | undefined;
  needed: NeededApproval[];
  /**
   * The organization's models could not be read: every model counts as outside, so the
   * evaluation may ask more than it would.
   */
  partial: boolean;
  /** The rules evaluated (the enabled ones), at their versions. */
  rules: RuleRef[];
}

/** Converts `RulesEvaluation` values from (`parse`) and to (`serialize`) their JSON form. */
export const RulesEvaluationSerializer = {
  parse(json: any, path = "$"): RulesEvaluation {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["facts", "in_use", "needed", "partial", "rules"]),
      facts: VersionFactsSerializer.parse(json["facts"], decodePath(path, "facts")),
      inUse:
        json["in_use"] != null
          ? InUseVersionSerializer.parse(json["in_use"], decodePath(path, "in_use"))
          : json["in_use"],
      needed: decodeList(
        json["needed"],
        path,
        "needed",
        (item: any, p: string, i: number) =>
          NeededApprovalSerializer.parse(item, decodePath(p, i))
      ),
      partial: decodeBoolean(json["partial"], path, "partial"),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        RuleRefSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: RulesEvaluation): any {
    return {
      ...extraProperties(value, ["facts", "inUse", "needed", "partial", "rules"]),
      facts: VersionFactsSerializer.serialize(value.facts),
      in_use:
        value.inUse != null ? InUseVersionSerializer.serialize(value.inUse) : value.inUse,
      needed: value.needed.map((item: any) => NeededApprovalSerializer.serialize(item)),
      partial: value.partial,
      rules: value.rules.map((item: any) => RuleRefSerializer.serialize(item)),
    };
  },
};
