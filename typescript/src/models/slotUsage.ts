// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Counted and consumed tokens of one scope target in one 2h slot. */
export interface SlotUsage {
  consumedTokens: number;
  countedTokens: number;
  scope: string;
  /**
   * `''` for the organization, the environment's id or `unassigned`, the
   * model, `<environment id or unassigned>/<model>`, the key's id, or the
   * principal's id.
   */
  scopeKey: string;
  slotStart: Date;
}

/** Converts `SlotUsage` values from (`parse`) and to (`serialize`) their JSON form. */
export const SlotUsageSerializer = {
  parse(json: any, path = "$"): SlotUsage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "consumed_tokens",
        "counted_tokens",
        "scope",
        "scope_key",
        "slot_start",
      ]),
      consumedTokens: decodeInteger(json["consumed_tokens"], path, "consumed_tokens"),
      countedTokens: decodeInteger(json["counted_tokens"], path, "counted_tokens"),
      scope: decodeString(json["scope"], path, "scope"),
      scopeKey: decodeString(json["scope_key"], path, "scope_key"),
      slotStart: decodeDateTime(json["slot_start"], path, "slot_start"),
    };
  },

  serialize(value: SlotUsage): any {
    return {
      ...extraProperties(value, [
        "consumedTokens",
        "countedTokens",
        "scope",
        "scopeKey",
        "slotStart",
      ]),
      consumed_tokens: value.consumedTokens,
      counted_tokens: value.countedTokens,
      scope: value.scope,
      scope_key: value.scopeKey,
      slot_start: value.slotStart,
    };
  },
};
