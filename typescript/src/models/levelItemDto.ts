// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type EgressLevelSourceDto,
  EgressLevelSourceDtoSerializer,
} from "./egressLevelSourceDto.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface LevelItemDto {
  acceptedAt?: string | null | undefined;
  /** Who wrote the organization's entry (an acceptance), when recorded. */
  acceptedBy?: string | null | undefined;
  applied: boolean;
  destination: string;
  expiresAt?: string | null | undefined;
  /**
   * The platform rule the item comes from (`platform`,
   * `platform_rule_reference`).
   */
  reference?: string | null | undefined;
  rule: EgressRuleDto;
  source: EgressLevelSourceDto | (string & {});
}

/** Converts `LevelItemDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const LevelItemDtoSerializer = {
  parse(json: any, path = "$"): LevelItemDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "accepted_at",
        "accepted_by",
        "applied",
        "destination",
        "expires_at",
        "reference",
        "rule",
        "source",
      ]),
      acceptedAt:
        json["accepted_at"] != null
          ? decodeString(json["accepted_at"], path, "accepted_at")
          : json["accepted_at"],
      acceptedBy:
        json["accepted_by"] != null
          ? decodeString(json["accepted_by"], path, "accepted_by")
          : json["accepted_by"],
      applied: decodeBoolean(json["applied"], path, "applied"),
      destination: decodeString(json["destination"], path, "destination"),
      expiresAt:
        json["expires_at"] != null
          ? decodeString(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      reference:
        json["reference"] != null
          ? decodeString(json["reference"], path, "reference")
          : json["reference"],
      rule: EgressRuleDtoSerializer.parse(json["rule"], decodePath(path, "rule")),
      source: EgressLevelSourceDtoSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: LevelItemDto): any {
    return {
      ...extraProperties(value, [
        "acceptedAt",
        "acceptedBy",
        "applied",
        "destination",
        "expiresAt",
        "reference",
        "rule",
        "source",
      ]),
      accepted_at: value.acceptedAt,
      accepted_by: value.acceptedBy,
      applied: value.applied,
      destination: value.destination,
      expires_at: value.expiresAt,
      reference: value.reference,
      rule: EgressRuleDtoSerializer.serialize(value.rule),
      source: EgressLevelSourceDtoSerializer.serialize(value.source),
    };
  },
};
