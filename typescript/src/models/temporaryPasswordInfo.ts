// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type TemporaryPasswordState,
  TemporaryPasswordStateSerializer,
} from "./temporaryPasswordState.js";
import {
  type TemporaryPasswordUnavailableReason,
  TemporaryPasswordUnavailableReasonSerializer,
} from "./temporaryPasswordUnavailableReason.js";
/**
 * The caller's temporary password for one database. The password itself is
 * known to the client that generated it, and to nobody else.
 */
export interface TemporaryPasswordInfo {
  /** Whether one can be asked for: `false` comes with a reason. */
  available: boolean;
  /** When it ends, or ended, by itself. */
  expiresAt?: Date | null | undefined;
  /** The longest one may last, in minutes (0: none). */
  maxMinutes: number;
  /**
   * The `password_id` it was asked for with: a client that made one can tell
   * that another one took its place.
   */
  passwordId?: string | null | undefined;
  state: TemporaryPasswordState | (string & {});
  unavailableReason?:
    | (TemporaryPasswordUnavailableReason | (string & {}))
    | null
    | undefined;
}

/** Converts `TemporaryPasswordInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemporaryPasswordInfoSerializer = {
  parse(json: any, path = "$"): TemporaryPasswordInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "expires_at",
        "max_minutes",
        "password_id",
        "state",
        "unavailable_reason",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      expiresAt:
        json["expires_at"] != null
          ? decodeDateTime(json["expires_at"], path, "expires_at")
          : json["expires_at"],
      maxMinutes: decodeInteger(json["max_minutes"], path, "max_minutes"),
      passwordId:
        json["password_id"] != null
          ? decodeString(json["password_id"], path, "password_id")
          : json["password_id"],
      state: TemporaryPasswordStateSerializer.parse(
        json["state"],
        decodePath(path, "state")
      ),
      unavailableReason:
        json["unavailable_reason"] != null
          ? TemporaryPasswordUnavailableReasonSerializer.parse(
              json["unavailable_reason"],
              decodePath(path, "unavailable_reason")
            )
          : json["unavailable_reason"],
    };
  },

  serialize(value: TemporaryPasswordInfo): any {
    return {
      ...extraProperties(value, [
        "available",
        "expiresAt",
        "maxMinutes",
        "passwordId",
        "state",
        "unavailableReason",
      ]),
      available: value.available,
      expires_at: value.expiresAt,
      max_minutes: value.maxMinutes,
      password_id: value.passwordId,
      state: TemporaryPasswordStateSerializer.serialize(value.state),
      unavailable_reason:
        value.unavailableReason != null
          ? TemporaryPasswordUnavailableReasonSerializer.serialize(
              value.unavailableReason
            )
          : value.unavailableReason,
    };
  },
};
