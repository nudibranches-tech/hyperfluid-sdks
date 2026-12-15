// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type NeededApproval, NeededApprovalSerializer } from "./neededApproval.js";
import { type RuleRef, RuleRefSerializer } from "./ruleRef.js";
import { type VersionFacts, VersionFactsSerializer } from "./versionFacts.js";
/**
 * What the Production pin of a release asks under the catalog's rules
 * (`GET .../releases/{id}/rules`), against what Production runs.
 */
export interface ReleaseRules {
  /** The rules of `unmet` the caller may approve on the release now. */
  canApprove: string[];
  facts: VersionFacts;
  /**
   * Every approval the release needs, each approver resolved without the writers of what it
   * carries.
   */
  needed: NeededApproval[];
  /** The organization's models could not be read (see [`RulesEvaluation::partial`]). */
  partial: boolean;
  /** The rules evaluated, at their versions. */
  rules: RuleRef[];
  /** What an approval of the release binds to: send it back with one. */
  subjectHash: string;
  /**
   * The approvals neither its Changes nor the release itself hold: the pin is refused
   * (`rules_not_approved`) until they are given, here or on the Changes.
   */
  unmet: NeededApproval[];
}

/** Converts `ReleaseRules` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReleaseRulesSerializer = {
  parse(json: any, path = "$"): ReleaseRules {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "can_approve",
        "facts",
        "needed",
        "partial",
        "rules",
        "subject_hash",
        "unmet",
      ]),
      canApprove: decodeList(
        json["can_approve"],
        path,
        "can_approve",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      facts: VersionFactsSerializer.parse(json["facts"], decodePath(path, "facts")),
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
      subjectHash: decodeString(json["subject_hash"], path, "subject_hash"),
      unmet: decodeList(json["unmet"], path, "unmet", (item: any, p: string, i: number) =>
        NeededApprovalSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: ReleaseRules): any {
    return {
      ...extraProperties(value, [
        "canApprove",
        "facts",
        "needed",
        "partial",
        "rules",
        "subjectHash",
        "unmet",
      ]),
      can_approve: value.canApprove,
      facts: VersionFactsSerializer.serialize(value.facts),
      needed: value.needed.map((item: any) => NeededApprovalSerializer.serialize(item)),
      partial: value.partial,
      rules: value.rules.map((item: any) => RuleRefSerializer.serialize(item)),
      subject_hash: value.subjectHash,
      unmet: value.unmet.map((item: any) => NeededApprovalSerializer.serialize(item)),
    };
  },
};
