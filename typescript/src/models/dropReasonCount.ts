// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodeString,
} from "../decode.js";
/** How many flows were dropped for one reason. */
export interface DropReasonCount {
  flows: number;
  /** The end of the last window with a drop of this reason. */
  lastSeen?: Date | null | undefined;
  /** The reason is a policy denial: the drop a missing link causes. */
  policyDenied: boolean;
  /**
   * The reason as the network layer names it. A client translates the ones it knows and shows
   * the raw value otherwise.
   */
  reason: string;
}

/** Converts `DropReasonCount` values from (`parse`) and to (`serialize`) their JSON form. */
export const DropReasonCountSerializer = {
  parse(json: any, path = "$"): DropReasonCount {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["flows", "last_seen", "policy_denied", "reason"]),
      flows: decodeInteger(json["flows"], path, "flows"),
      lastSeen:
        json["last_seen"] != null
          ? decodeDateTime(json["last_seen"], path, "last_seen")
          : json["last_seen"],
      policyDenied: decodeBoolean(json["policy_denied"], path, "policy_denied"),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: DropReasonCount): any {
    return {
      ...extraProperties(value, ["flows", "lastSeen", "policyDenied", "reason"]),
      flows: value.flows,
      last_seen: value.lastSeen,
      policy_denied: value.policyDenied,
      reason: value.reason,
    };
  },
};
