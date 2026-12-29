// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type Acknowledgement, AcknowledgementSerializer } from "./acknowledgement.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type DirectChangeText, DirectChangeTextSerializer } from "./directChangeText.js";
import { type GroupRef, GroupRefSerializer } from "./groupRef.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
import { type RoleRef, RoleRefSerializer } from "./roleRef.js";
/** One change of access made outside a request. */
export interface DirectAccessChangeResponse {
  acknowledgement?: Acknowledgement | null | undefined;
  actor?: PrincipalRef | null | undefined;
  actorUnknown: boolean;
  attributeKey?: string | null | undefined;
  bypassedRule?: (ApprovalRuleKey | (string & {})) | null | undefined;
  /**
   * `grant`, `revoke`, `role_bind`, `role_unbind`, `member_add`,
   * `member_remove`, `org_member_remove`, `role_widen`, `role_narrow`,
   * `org_role_assign`, `invitation_role`, `deny_lifted`, `attribute_set` or
   * `guardrail_removed`.
   */
  change: string;
  createdAt: Date;
  /** `allow` or `deny`. */
  effect?: string | null | undefined;
  expiresAt?: Date | null | undefined;
  group?: GroupRef | null | undefined;
  id: string;
  permissionKey?: string | null | undefined;
  role?: RoleRef | null | undefined;
  scopePath?: string | null | undefined;
  target?: PrincipalRef | null | undefined;
  untrustedText: DirectChangeText;
}

/** Converts `DirectAccessChangeResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangeResponseSerializer = {
  parse(json: any, path = "$"): DirectAccessChangeResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "acknowledgement",
        "actor",
        "actor_unknown",
        "attribute_key",
        "bypassed_rule",
        "change",
        "created_at",
        "effect",
        "expires_at",
        "group",
        "id",
        "permission_key",
        "role",
        "scope_path",
        "target",
        "untrusted_text",
      ]),
      acknowledgement:
        json["acknowledgement"] != null
          ? AcknowledgementSerializer.parse(
              json["acknowledgement"],
              decodePath(path, "acknowledgement")
            )
          : json["acknowledgement"],
      actor:
        json["actor"] != null
          ? PrincipalRefSerializer.parse(json["actor"], decodePath(path, "actor"))
          : json["actor"],
      actorUnknown: decodeBoolean(json["actor_unknown"], path, "actor_unknown"),
      attributeKey:
        json["attribute_key"] != null
          ? decodeString(json["attribute_key"], path, "attribute_key")
          : json["attribute_key"],
      bypassedRule:
        json["bypassed_rule"] != null
          ? ApprovalRuleKeySerializer.parse(
              json["bypassed_rule"],
              decodePath(path, "bypassed_rule")
            )
          : json["bypassed_rule"],
      change: decodeString(json["change"], path, "change"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      effect:
        json["effect"] != null
          ? decodeString(json["effect"], path, "effect")
          : json["effect"],
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      group:
        json["group"] != null
          ? GroupRefSerializer.parse(json["group"], decodePath(path, "group"))
          : json["group"],
      id: decodeString(json["id"], path, "id"),
      permissionKey:
        json["permission_key"] != null
          ? decodeString(json["permission_key"], path, "permission_key")
          : json["permission_key"],
      role:
        json["role"] != null
          ? RoleRefSerializer.parse(json["role"], decodePath(path, "role"))
          : json["role"],
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
      target:
        json["target"] != null
          ? PrincipalRefSerializer.parse(json["target"], decodePath(path, "target"))
          : json["target"],
      untrustedText: DirectChangeTextSerializer.parse(
        json["untrusted_text"],
        decodePath(path, "untrusted_text")
      ),
    };
  },

  serialize(value: DirectAccessChangeResponse): any {
    return {
      ...extraProperties(value, [
        "acknowledgement",
        "actor",
        "actorUnknown",
        "attributeKey",
        "bypassedRule",
        "change",
        "createdAt",
        "effect",
        "expiresAt",
        "group",
        "id",
        "permissionKey",
        "role",
        "scopePath",
        "target",
        "untrustedText",
      ]),
      acknowledgement:
        value.acknowledgement != null
          ? AcknowledgementSerializer.serialize(value.acknowledgement)
          : value.acknowledgement,
      actor:
        value.actor != null ? PrincipalRefSerializer.serialize(value.actor) : value.actor,
      actor_unknown: value.actorUnknown,
      attribute_key: value.attributeKey,
      bypassed_rule:
        value.bypassedRule != null
          ? ApprovalRuleKeySerializer.serialize(value.bypassedRule)
          : value.bypassedRule,
      change: value.change,
      created_at: value.createdAt,
      effect: value.effect,
      expires_at: value.expiresAt,
      group:
        value.group != null ? GroupRefSerializer.serialize(value.group) : value.group,
      id: value.id,
      permission_key: value.permissionKey,
      role: value.role != null ? RoleRefSerializer.serialize(value.role) : value.role,
      scope_path: value.scopePath,
      target:
        value.target != null
          ? PrincipalRefSerializer.serialize(value.target)
          : value.target,
      untrusted_text: DirectChangeTextSerializer.serialize(value.untrustedText),
    };
  },
};
