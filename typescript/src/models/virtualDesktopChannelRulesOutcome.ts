// this file is @generated
import { decodeString } from "../decode.js";
/** What became of a channel rule change whose audit row was already written. */
export const VirtualDesktopChannelRulesOutcome = {
  NotStored: "not_stored",
} as const;
export type VirtualDesktopChannelRulesOutcome =
  (typeof VirtualDesktopChannelRulesOutcome)[keyof typeof VirtualDesktopChannelRulesOutcome];

/** Converts `VirtualDesktopChannelRulesOutcome` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelRulesOutcomeSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelRulesOutcome {
    return decodeString(json, path) as VirtualDesktopChannelRulesOutcome;
  },

  serialize(value: VirtualDesktopChannelRulesOutcome | (string & {})): any {
    return value;
  },
};
