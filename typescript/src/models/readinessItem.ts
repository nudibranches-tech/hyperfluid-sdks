// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ReadinessFix, ReadinessFixSerializer } from "./readinessFix.js";
/** One thing the environment still needs before an app goes from a need to a running build. */
export interface ReadinessItem {
  /** Starting is pointless while it holds: no app could be built. */
  blocking: boolean;
  /** The caller may fix it themselves, at `fix`. Otherwise they ask an administrator. */
  canFix: boolean;
  /** When the model was last checked, for a model item. */
  checkedAt?: Date | null | undefined;
  /**
   * `model_not_configured`, `model_auth_failed`, `model_secret_missing`, `model_not_ready`,
   * `model_unsupported`, `model_unchecked`, `forge_missing`, `forge_unchecked`,
   * `workstation_permission_missing`, `runner_permission_missing`, `rights_unchecked`,
   * `unavailable`…
   */
  code: string;
  fix?: (ReadinessFix | (string & {})) | null | undefined;
  /** The plain sentence, in English: the console says its own, by code. */
  text: string;
}

/** Converts `ReadinessItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReadinessItemSerializer = {
  parse(json: any, path = "$"): ReadinessItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "blocking",
        "can_fix",
        "checked_at",
        "code",
        "fix",
        "text",
      ]),
      blocking: decodeBoolean(json["blocking"], path, "blocking"),
      canFix: decodeBoolean(json["can_fix"], path, "can_fix"),
      checkedAt:
        json["checked_at"] != null
          ? decodeDateTime(json["checked_at"], path, "checked_at")
          : json["checked_at"],
      code: decodeString(json["code"], path, "code"),
      fix:
        json["fix"] != null
          ? ReadinessFixSerializer.parse(json["fix"], decodePath(path, "fix"))
          : json["fix"],
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: ReadinessItem): any {
    return {
      ...extraProperties(value, [
        "blocking",
        "canFix",
        "checkedAt",
        "code",
        "fix",
        "text",
      ]),
      blocking: value.blocking,
      can_fix: value.canFix,
      checked_at: value.checkedAt,
      code: value.code,
      fix: value.fix != null ? ReadinessFixSerializer.serialize(value.fix) : value.fix,
      text: value.text,
    };
  },
};
