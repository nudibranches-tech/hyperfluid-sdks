// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface TargetLine {
  endsAt?: Date | null | undefined;
  /** A role name, or a permission key for a single-permission grant. */
  label: string;
  scopePath?: string | null | undefined;
}

/** Converts `TargetLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const TargetLineSerializer = {
  parse(json: any, path = "$"): TargetLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ends_at", "label", "scope_path"]),
      endsAt:
        json["ends_at"] != null
          ? decodeDateTime(json["ends_at"], path, "ends_at")
          : json["ends_at"],
      label: decodeString(json["label"], path, "label"),
      scopePath:
        json["scope_path"] != null
          ? decodeString(json["scope_path"], path, "scope_path")
          : json["scope_path"],
    };
  },

  serialize(value: TargetLine): any {
    return {
      ...extraProperties(value, ["endsAt", "label", "scopePath"]),
      ends_at: value.endsAt,
      label: value.label,
      scope_path: value.scopePath,
    };
  },
};
