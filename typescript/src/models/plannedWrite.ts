// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlannedEffect, PlannedEffectSerializer } from "./plannedEffect.js";
import { type PrincipalRef, PrincipalRefSerializer } from "./principalRef.js";
/** One write approving would make. */
export interface PlannedWrite {
  /** The end of what the slot holds today. */
  currentEndsAt?: Date | null | undefined;
  effect: PlannedEffect | (string & {});
  /** When the access would end if approved now; `None` has no end. */
  endsAt?: Date | null | undefined;
  principal: PrincipalRef;
  /** `None` is organization-wide. */
  scopePath?: string | null | undefined;
}

/** Converts `PlannedWrite` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlannedWriteSerializer = {
  parse(json: any, path = "$"): PlannedWrite {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current_ends_at",
        "effect",
        "ends_at",
        "principal",
        "scope_path",
      ]),
      currentEndsAt:
        json["current_ends_at"] != null
          ? decodeDateTime(json["current_ends_at"], path, "current_ends_at")
          : json["current_ends_at"],
      effect: PlannedEffectSerializer.parse(json["effect"], decodePath(path, "effect")),
      endsAt:
        json["ends_at"] != null
          ? decodeDateTime(json["ends_at"], path, "ends_at")
          : json["ends_at"],
      principal: PrincipalRefSerializer.parse(
        json["principal"],
        decodePath(path, "principal")
      ),
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: PlannedWrite): any {
    return {
      ...extraProperties(value, [
        "currentEndsAt",
        "effect",
        "endsAt",
        "principal",
        "scopePath",
      ]),
      current_ends_at: value.currentEndsAt,
      effect: PlannedEffectSerializer.serialize(value.effect),
      ends_at: value.endsAt,
      principal: PrincipalRefSerializer.serialize(value.principal),
      scope_path: value.scopePath,
    };
  },
};
