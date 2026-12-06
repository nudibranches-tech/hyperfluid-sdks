// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RegisterPerson, RegisterPersonSerializer } from "./registerPerson.js";
import { type RegisterRoute, RegisterRouteSerializer } from "./registerRoute.js";
import { type RequestPayload, RequestPayloadSerializer } from "./requestPayload.js";
/** One line of the register: a request, or a change of access made outside one. */
export interface AccessRequestRegisterItem {
  appliedAt?: Date | null | undefined;
  /** Approvals that count. */
  approvals: number;
  approvers: RegisterPerson[];
  closure?: string | null | undefined;
  createdAt: Date;
  decidedAt?: Date | null | undefined;
  id: string;
  /** The request kind, or the kind of direct change. */
  kind: string;
  /**
   * The organization's name when the entry was recorded: it survives the
   * organization's deletion.
   */
  organizationName?: string | null | undefined;
  payload?: RequestPayload | null | undefined;
  person?: RegisterPerson | null | undefined;
  requiredApprovals?: number | null | undefined;
  route: RegisterRoute | (string & {});
  ruleKey?: string | null | undefined;
  /** The request's state; absent for a direct change. */
  state?: string | null | undefined;
}

/** Converts `AccessRequestRegisterItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestRegisterItemSerializer = {
  parse(json: any, path = "$"): AccessRequestRegisterItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied_at",
        "approvals",
        "approvers",
        "closure",
        "created_at",
        "decided_at",
        "id",
        "kind",
        "organization_name",
        "payload",
        "person",
        "required_approvals",
        "route",
        "rule_key",
        "state",
      ]),
      appliedAt:
        json["applied_at"] != null
          ? decodeDateTime(json["applied_at"], path, "applied_at")
          : json["applied_at"],
      approvals: decodeInteger(json["approvals"], path, "approvals"),
      approvers: decodeList(
        json["approvers"],
        path,
        "approvers",
        (item: any, p: string, i: number) =>
          RegisterPersonSerializer.parse(item, decodePath(p, i))
      ),
      closure:
        json["closure"] != null
          ? decodeString(json["closure"], path, "closure")
          : json["closure"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      decidedAt:
        json["decided_at"] != null
          ? decodeDateTime(json["decided_at"], path, "decided_at")
          : json["decided_at"],
      id: decodeString(json["id"], path, "id"),
      kind: decodeString(json["kind"], path, "kind"),
      organizationName:
        json["organization_name"] != null
          ? decodeString(json["organization_name"], path, "organization_name")
          : json["organization_name"],
      payload:
        json["payload"] != null
          ? RequestPayloadSerializer.parse(json["payload"], decodePath(path, "payload"))
          : json["payload"],
      person:
        json["person"] != null
          ? RegisterPersonSerializer.parse(json["person"], decodePath(path, "person"))
          : json["person"],
      requiredApprovals:
        json["required_approvals"] != null
          ? decodeInteger(json["required_approvals"], path, "required_approvals")
          : json["required_approvals"],
      route: RegisterRouteSerializer.parse(json["route"], decodePath(path, "route")),
      ruleKey:
        json["rule_key"] != null
          ? decodeString(json["rule_key"], path, "rule_key")
          : json["rule_key"],
      state:
        json["state"] != null
          ? decodeString(json["state"], path, "state")
          : json["state"],
    };
  },

  serialize(value: AccessRequestRegisterItem): any {
    return {
      ...extraProperties(value, [
        "appliedAt",
        "approvals",
        "approvers",
        "closure",
        "createdAt",
        "decidedAt",
        "id",
        "kind",
        "organizationName",
        "payload",
        "person",
        "requiredApprovals",
        "route",
        "ruleKey",
        "state",
      ]),
      applied_at: value.appliedAt,
      approvals: value.approvals,
      approvers: value.approvers.map((item: any) =>
        RegisterPersonSerializer.serialize(item)
      ),
      closure: value.closure,
      created_at: value.createdAt,
      decided_at: value.decidedAt,
      id: value.id,
      kind: value.kind,
      organization_name: value.organizationName,
      payload:
        value.payload != null
          ? RequestPayloadSerializer.serialize(value.payload)
          : value.payload,
      person:
        value.person != null
          ? RegisterPersonSerializer.serialize(value.person)
          : value.person,
      required_approvals: value.requiredApprovals,
      route: RegisterRouteSerializer.serialize(value.route),
      rule_key: value.ruleKey,
      state: value.state,
    };
  },
};
