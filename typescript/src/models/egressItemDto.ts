// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressItemStatusDto,
  EgressItemStatusDtoSerializer,
} from "./egressItemStatusDto.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";
import {
  type EgressWaitingForDto,
  EgressWaitingForDtoSerializer,
} from "./egressWaitingForDto.js";

export interface EgressItemDto {
  comment?: string | null | undefined;
  /** `example.com:443/TCP`. */
  destination: string;
  expiresAt?: string | null | undefined;
  heldByEnvironment: boolean;
  /** The organization's list holds it (the environment's list must too). */
  heldByOrganization: boolean;
  /** Stable identity of the item inside its list (destination and port entry). */
  key: string;
  list: string;
  /** The platform offers it: a reviewer of the organization may accept it alone. */
  offeredByPlatform: boolean;
  reviewedAt?: string | null | undefined;
  reviewedBy?: string | null | undefined;
  rule: EgressRuleDto;
  status: EgressItemStatusDto | (string & {});
  waitingFor?: (EgressWaitingForDto | (string & {})) | null | undefined;
}

/** Converts `EgressItemDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressItemDtoSerializer = {
  parse(json: any, path = "$"): EgressItemDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "comment",
        "destination",
        "expires_at",
        "held_by_environment",
        "held_by_organization",
        "key",
        "list",
        "offered_by_platform",
        "reviewed_at",
        "reviewed_by",
        "rule",
        "status",
        "waiting_for",
      ]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      destination: decodeString(json["destination"], path, "destination"),
      expiresAt:
        json["expires_at"] != null
          ? decodeString(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      heldByEnvironment: decodeBoolean(
        json["held_by_environment"],
        path,
        "held_by_environment"
      ),
      heldByOrganization: decodeBoolean(
        json["held_by_organization"],
        path,
        "held_by_organization"
      ),
      key: decodeString(json["key"], path, "key"),
      list: decodeString(json["list"], path, "list"),
      offeredByPlatform: decodeBoolean(
        json["offered_by_platform"],
        path,
        "offered_by_platform"
      ),
      reviewedAt:
        json["reviewed_at"] != null
          ? decodeString(json["reviewed_at"], path, "reviewed_at")
          : json["reviewed_at"],
      reviewedBy:
        json["reviewed_by"] != null
          ? decodeString(json["reviewed_by"], path, "reviewed_by")
          : json["reviewed_by"],
      rule: EgressRuleDtoSerializer.parse(json["rule"], decodePath(path, "rule")),
      status: EgressItemStatusDtoSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      waitingFor:
        json["waiting_for"] != null
          ? EgressWaitingForDtoSerializer.parse(
              json["waiting_for"],
              decodePath(path, "waiting_for")
            )
          : json["waiting_for"],
    };
  },

  serialize(value: EgressItemDto): any {
    return {
      ...extraProperties(value, [
        "comment",
        "destination",
        "expiresAt",
        "heldByEnvironment",
        "heldByOrganization",
        "key",
        "list",
        "offeredByPlatform",
        "reviewedAt",
        "reviewedBy",
        "rule",
        "status",
        "waitingFor",
      ]),
      comment: value.comment,
      destination: value.destination,
      expires_at: value.expiresAt,
      held_by_environment: value.heldByEnvironment,
      held_by_organization: value.heldByOrganization,
      key: value.key,
      list: value.list,
      offered_by_platform: value.offeredByPlatform,
      reviewed_at: value.reviewedAt,
      reviewed_by: value.reviewedBy,
      rule: EgressRuleDtoSerializer.serialize(value.rule),
      status: EgressItemStatusDtoSerializer.serialize(value.status),
      waiting_for:
        value.waitingFor != null
          ? EgressWaitingForDtoSerializer.serialize(value.waitingFor)
          : value.waitingFor,
    };
  },
};
