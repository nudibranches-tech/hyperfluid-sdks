// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AlertLevel, AlertLevelSerializer } from "./alertLevel.js";
import { type CveAction, CveActionSerializer } from "./cveAction.js";
import {
  type EnforcementStatus,
  EnforcementStatusSerializer,
} from "./enforcementStatus.js";
import { type PolicyMode, PolicyModeSerializer } from "./policyMode.js";
import { type RuleMatch, RuleMatchSerializer } from "./ruleMatch.js";
/** One (workload, rule) violation and what was done about it. */
export interface CveEnforcement {
  actions: (CveAction | (string & {}))[];
  alertLevel: AlertLevel | (string & {});
  appliedAt?: Date | null | undefined;
  /** `organization` | `platform` | `unattributed`. */
  attribution: string;
  enforceAt?: Date | null | undefined;
  firstSeenAt: Date;
  harborId?: string | null | undefined;
  id: string;
  lastEvaluatedAt: Date;
  matched: RuleMatch;
  mode: PolicyMode | (string & {});
  namespace: string;
  organizationId?: string | null | undefined;
  quarantineName?: string | null | undefined;
  releasedAt?: Date | null | undefined;
  ruleId: string;
  ruleName: string;
  status: EnforcementStatus | (string & {});
  statusMessage?: string | null | undefined;
  /** One line: the matched CVEs and the highest score. */
  summary: string;
  workloadKind: string;
  workloadName: string;
}

/** Converts `CveEnforcement` values from (`parse`) and to (`serialize`) their JSON form. */
export const CveEnforcementSerializer = {
  parse(json: any, path = "$"): CveEnforcement {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actions",
        "alert_level",
        "applied_at",
        "attribution",
        "enforce_at",
        "first_seen_at",
        "harbor_id",
        "id",
        "last_evaluated_at",
        "matched",
        "mode",
        "namespace",
        "organization_id",
        "quarantine_name",
        "released_at",
        "rule_id",
        "rule_name",
        "status",
        "status_message",
        "summary",
        "workload_kind",
        "workload_name",
      ]),
      actions: decodeList(
        json["actions"],
        path,
        "actions",
        (item: any, p: string, i: number) =>
          CveActionSerializer.parse(item, decodePath(p, i))
      ),
      alertLevel: AlertLevelSerializer.parse(
        json["alert_level"],
        decodePath(path, "alert_level")
      ),
      appliedAt:
        json["applied_at"] != null
          ? decodeDateTime(json["applied_at"], path, "applied_at")
          : json["applied_at"],
      attribution: decodeString(json["attribution"], path, "attribution"),
      enforceAt:
        json["enforce_at"] != null
          ? decodeDateTime(json["enforce_at"], path, "enforce_at")
          : json["enforce_at"],
      firstSeenAt: decodeDateTime(json["first_seen_at"], path, "first_seen_at"),
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      lastEvaluatedAt: decodeDateTime(
        json["last_evaluated_at"],
        path,
        "last_evaluated_at"
      ),
      matched: RuleMatchSerializer.parse(json["matched"], decodePath(path, "matched")),
      mode: PolicyModeSerializer.parse(json["mode"], decodePath(path, "mode")),
      namespace: decodeString(json["namespace"], path, "namespace"),
      organizationId:
        json["organization_id"] != null
          ? decodeString(json["organization_id"], path, "organization_id")
          : json["organization_id"],
      quarantineName:
        json["quarantine_name"] != null
          ? decodeString(json["quarantine_name"], path, "quarantine_name")
          : json["quarantine_name"],
      releasedAt:
        json["released_at"] != null
          ? decodeDateTime(json["released_at"], path, "released_at")
          : json["released_at"],
      ruleId: decodeString(json["rule_id"], path, "rule_id"),
      ruleName: decodeString(json["rule_name"], path, "rule_name"),
      status: EnforcementStatusSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      statusMessage:
        json["status_message"] != null
          ? decodeString(json["status_message"], path, "status_message")
          : json["status_message"],
      summary: decodeString(json["summary"], path, "summary"),
      workloadKind: decodeString(json["workload_kind"], path, "workload_kind"),
      workloadName: decodeString(json["workload_name"], path, "workload_name"),
    };
  },

  serialize(value: CveEnforcement): any {
    return {
      ...extraProperties(value, [
        "actions",
        "alertLevel",
        "appliedAt",
        "attribution",
        "enforceAt",
        "firstSeenAt",
        "harborId",
        "id",
        "lastEvaluatedAt",
        "matched",
        "mode",
        "namespace",
        "organizationId",
        "quarantineName",
        "releasedAt",
        "ruleId",
        "ruleName",
        "status",
        "statusMessage",
        "summary",
        "workloadKind",
        "workloadName",
      ]),
      actions: value.actions.map((item: any) => CveActionSerializer.serialize(item)),
      alert_level: AlertLevelSerializer.serialize(value.alertLevel),
      applied_at: value.appliedAt,
      attribution: value.attribution,
      enforce_at: value.enforceAt,
      first_seen_at: value.firstSeenAt,
      harbor_id: value.harborId,
      id: value.id,
      last_evaluated_at: value.lastEvaluatedAt,
      matched: RuleMatchSerializer.serialize(value.matched),
      mode: PolicyModeSerializer.serialize(value.mode),
      namespace: value.namespace,
      organization_id: value.organizationId,
      quarantine_name: value.quarantineName,
      released_at: value.releasedAt,
      rule_id: value.ruleId,
      rule_name: value.ruleName,
      status: EnforcementStatusSerializer.serialize(value.status),
      status_message: value.statusMessage,
      summary: value.summary,
      workload_kind: value.workloadKind,
      workload_name: value.workloadName,
    };
  },
};
