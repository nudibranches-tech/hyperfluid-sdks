// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type VerdictEvidence, VerdictEvidenceSerializer } from "./verdictEvidence.js";
import { type VerdictRule, VerdictRuleSerializer } from "./verdictRule.js";
/**
 * A data-access verdict on an AI agent's service account. While `active`, the
 * account reads nothing on any data dock.
 */
export interface AgentVerdictDto {
  active: boolean;
  createdAt: Date;
  evidence: VerdictEvidence;
  id: string;
  liftReason?: string | null | undefined;
  liftedAt?: Date | null | undefined;
  /** The Keycloak subject of the human who lifted it. */
  liftedBy?: string | null | undefined;
  /** The name of the human who lifted it, when it can be resolved. */
  liftedByName?: string | null | undefined;
  organizationId: string;
  rule: VerdictRule | (string & {});
  serviceAccountId: string;
  /** The account's name, when it can be resolved. */
  serviceAccountName?: string | null | undefined;
}

/** Converts `AgentVerdictDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const AgentVerdictDtoSerializer = {
  parse(json: any, path = "$"): AgentVerdictDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active",
        "created_at",
        "evidence",
        "id",
        "lift_reason",
        "lifted_at",
        "lifted_by",
        "lifted_by_name",
        "organization_id",
        "rule",
        "service_account_id",
        "service_account_name",
      ]),
      active: decodeBoolean(json["active"], path, "active"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      evidence: VerdictEvidenceSerializer.parse(
        json["evidence"],
        decodePath(path, "evidence")
      ),
      id: decodeString(json["id"], path, "id"),
      liftReason:
        json["lift_reason"] != null
          ? decodeString(json["lift_reason"], path, "lift_reason")
          : json["lift_reason"],
      liftedAt:
        json["lifted_at"] != null
          ? decodeDateTime(json["lifted_at"], path, "lifted_at")
          : json["lifted_at"],
      liftedBy:
        json["lifted_by"] != null
          ? decodeString(json["lifted_by"], path, "lifted_by")
          : json["lifted_by"],
      liftedByName:
        json["lifted_by_name"] != null
          ? decodeString(json["lifted_by_name"], path, "lifted_by_name")
          : json["lifted_by_name"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      rule: VerdictRuleSerializer.parse(json["rule"], decodePath(path, "rule")),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
      serviceAccountName:
        json["service_account_name"] != null
          ? decodeString(json["service_account_name"], path, "service_account_name")
          : json["service_account_name"],
    };
  },

  serialize(value: AgentVerdictDto): any {
    return {
      ...extraProperties(value, [
        "active",
        "createdAt",
        "evidence",
        "id",
        "liftReason",
        "liftedAt",
        "liftedBy",
        "liftedByName",
        "organizationId",
        "rule",
        "serviceAccountId",
        "serviceAccountName",
      ]),
      active: value.active,
      created_at: value.createdAt,
      evidence: VerdictEvidenceSerializer.serialize(value.evidence),
      id: value.id,
      lift_reason: value.liftReason,
      lifted_at: value.liftedAt,
      lifted_by: value.liftedBy,
      lifted_by_name: value.liftedByName,
      organization_id: value.organizationId,
      rule: VerdictRuleSerializer.serialize(value.rule),
      service_account_id: value.serviceAccountId,
      service_account_name: value.serviceAccountName,
    };
  },
};
