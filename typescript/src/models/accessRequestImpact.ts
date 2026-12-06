// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EligibilityBasis, EligibilityBasisSerializer } from "./eligibilityBasis.js";
import { type ExtensionChain, ExtensionChainSerializer } from "./extensionChain.js";
import { type HoldersSummary, HoldersSummarySerializer } from "./holdersSummary.js";
import { type ImpactKey, ImpactKeySerializer } from "./impactKey.js";
import { type ImpactScope, ImpactScopeSerializer } from "./impactScope.js";
import { type PlannedWrite, PlannedWriteSerializer } from "./plannedWrite.js";
import { type RuleSummary, RuleSummarySerializer } from "./ruleSummary.js";
import {
  type ServiceAccountImpact,
  ServiceAccountImpactSerializer,
} from "./serviceAccountImpact.js";
import { type TargetSummary, TargetSummarySerializer } from "./targetSummary.js";
/**
 * What approving a request would do, and what the viewer needs to know to
 * decide it.
 */
export interface AccessRequestImpact {
  eligibilityBasis?: EligibilityBasis | null | undefined;
  extension?: ExtensionChain | null | undefined;
  holdersHere?: HoldersSummary | null | undefined;
  /**
   * A digest of the request and of everything above that a decision rests
   * on, as this viewer is shown it. A decider sends it back with the
   * decision; the decision is refused (`IMPACT_CHANGED`) when what the
   * request says or what it would do is no longer what produced it. The
   * time-relative end of a planned write and the names of the holders are
   * left out: they move without the request changing.
   */
  impactHash: string;
  keys: ImpactKey[];
  /**
   * How many of the viewer's own requests the requester approved in the last
   * 30 days. Only for a viewer who can decide.
   */
  reciprocity30d?: number | null | undefined;
  /**
   * A `role_change` of a role the requester holds themselves: the change
   * widens their own access too.
   */
  requesterHoldsRole: boolean;
  /**
   * The role gained a permission that makes the request sensitive since it
   * was opened.
   */
  roleGrewSinceAsked: boolean;
  /**
   * The request is for a role: later edits of the role apply to the
   * requester.
   */
  rolesAreLive: boolean;
  rule: RuleSummary;
  scope: ImpactScope;
  serviceAccount?: ServiceAccountImpact | null | undefined;
  /**
   * How recent the decider's login must be for a decision, in seconds
   * (`STEP_UP_REQUIRED` otherwise). Absent when the platform asks nothing.
   */
  stepUpMaxAgeSecs?: number | null | undefined;
  /** The risk tags of the keys the requester does not hold yet, counted. */
  tagCounts: { [key: string]: number };
  targetToday?: TargetSummary | null | undefined;
  /** Empty once the request is no longer open. */
  writes: PlannedWrite[];
}

/** Converts `AccessRequestImpact` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestImpactSerializer = {
  parse(json: any, path = "$"): AccessRequestImpact {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "eligibility_basis",
        "extension",
        "holders_here",
        "impact_hash",
        "keys",
        "reciprocity_30d",
        "requester_holds_role",
        "role_grew_since_asked",
        "roles_are_live",
        "rule",
        "scope",
        "service_account",
        "step_up_max_age_secs",
        "tag_counts",
        "target_today",
        "writes",
      ]),
      eligibilityBasis:
        json["eligibility_basis"] != null
          ? EligibilityBasisSerializer.parse(
              json["eligibility_basis"],
              decodePath(path, "eligibility_basis")
            )
          : json["eligibility_basis"],
      extension:
        json["extension"] != null
          ? ExtensionChainSerializer.parse(
              json["extension"],
              decodePath(path, "extension")
            )
          : json["extension"],
      holdersHere:
        json["holders_here"] != null
          ? HoldersSummarySerializer.parse(
              json["holders_here"],
              decodePath(path, "holders_here")
            )
          : json["holders_here"],
      impactHash: decodeString(json["impact_hash"], path, "impact_hash"),
      keys: decodeList(json["keys"], path, "keys", (item: any, p: string, i: number) =>
        ImpactKeySerializer.parse(item, decodePath(p, i))
      ),
      reciprocity30d:
        json["reciprocity_30d"] != null
          ? decodeInteger(json["reciprocity_30d"], path, "reciprocity_30d")
          : json["reciprocity_30d"],
      requesterHoldsRole: decodeBoolean(
        json["requester_holds_role"],
        path,
        "requester_holds_role"
      ),
      roleGrewSinceAsked: decodeBoolean(
        json["role_grew_since_asked"],
        path,
        "role_grew_since_asked"
      ),
      rolesAreLive: decodeBoolean(json["roles_are_live"], path, "roles_are_live"),
      rule: RuleSummarySerializer.parse(json["rule"], decodePath(path, "rule")),
      scope: ImpactScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      serviceAccount:
        json["service_account"] != null
          ? ServiceAccountImpactSerializer.parse(
              json["service_account"],
              decodePath(path, "service_account")
            )
          : json["service_account"],
      stepUpMaxAgeSecs:
        json["step_up_max_age_secs"] != null
          ? decodeInteger(json["step_up_max_age_secs"], path, "step_up_max_age_secs")
          : json["step_up_max_age_secs"],
      tagCounts: decodeMap(
        json["tag_counts"],
        path,
        "tag_counts",
        (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
      ),
      targetToday:
        json["target_today"] != null
          ? TargetSummarySerializer.parse(
              json["target_today"],
              decodePath(path, "target_today")
            )
          : json["target_today"],
      writes: decodeList(
        json["writes"],
        path,
        "writes",
        (item: any, p: string, i: number) =>
          PlannedWriteSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AccessRequestImpact): any {
    return {
      ...extraProperties(value, [
        "eligibilityBasis",
        "extension",
        "holdersHere",
        "impactHash",
        "keys",
        "reciprocity30d",
        "requesterHoldsRole",
        "roleGrewSinceAsked",
        "rolesAreLive",
        "rule",
        "scope",
        "serviceAccount",
        "stepUpMaxAgeSecs",
        "tagCounts",
        "targetToday",
        "writes",
      ]),
      eligibility_basis:
        value.eligibilityBasis != null
          ? EligibilityBasisSerializer.serialize(value.eligibilityBasis)
          : value.eligibilityBasis,
      extension:
        value.extension != null
          ? ExtensionChainSerializer.serialize(value.extension)
          : value.extension,
      holders_here:
        value.holdersHere != null
          ? HoldersSummarySerializer.serialize(value.holdersHere)
          : value.holdersHere,
      impact_hash: value.impactHash,
      keys: value.keys.map((item: any) => ImpactKeySerializer.serialize(item)),
      reciprocity_30d: value.reciprocity30d,
      requester_holds_role: value.requesterHoldsRole,
      role_grew_since_asked: value.roleGrewSinceAsked,
      roles_are_live: value.rolesAreLive,
      rule: RuleSummarySerializer.serialize(value.rule),
      scope: ImpactScopeSerializer.serialize(value.scope),
      service_account:
        value.serviceAccount != null
          ? ServiceAccountImpactSerializer.serialize(value.serviceAccount)
          : value.serviceAccount,
      step_up_max_age_secs: value.stepUpMaxAgeSecs,
      tag_counts: value.tagCounts,
      target_today:
        value.targetToday != null
          ? TargetSummarySerializer.serialize(value.targetToday)
          : value.targetToday,
      writes: value.writes.map((item: any) => PlannedWriteSerializer.serialize(item)),
    };
  },
};
