// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualDesktopChannelRuleState,
  VirtualDesktopChannelRuleStateSerializer,
} from "./virtualDesktopChannelRuleState.js";
import {
  type VirtualDesktopChannelRulesOutcome,
  VirtualDesktopChannelRulesOutcomeSerializer,
} from "./virtualDesktopChannelRulesOutcome.js";
/**
 * Audit payload for a change of an organization's virtual desktop channel
 * rule. The actor is the enclosing request's `oauth_id`.
 */
export interface VirtualDesktopChannelRulesLog {
  /** The caller as `user:<uuid>` or `service_account:<uuid>`. */
  actor: string;
  after: VirtualDesktopChannelRuleState;
  before?: VirtualDesktopChannelRuleState | null | undefined;
  organizationId: string;
  outcome?: (VirtualDesktopChannelRulesOutcome | (string & {})) | null | undefined;
}

/** Converts `VirtualDesktopChannelRulesLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualDesktopChannelRulesLogSerializer = {
  parse(json: any, path = "$"): VirtualDesktopChannelRulesLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "actor",
        "after",
        "before",
        "organization_id",
        "outcome",
      ]),
      actor: decodeString(json["actor"], path, "actor"),
      after: VirtualDesktopChannelRuleStateSerializer.parse(
        json["after"],
        decodePath(path, "after")
      ),
      before:
        json["before"] != null
          ? VirtualDesktopChannelRuleStateSerializer.parse(
              json["before"],
              decodePath(path, "before")
            )
          : json["before"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      outcome:
        json["outcome"] != null
          ? VirtualDesktopChannelRulesOutcomeSerializer.parse(
              json["outcome"],
              decodePath(path, "outcome")
            )
          : json["outcome"],
    };
  },

  serialize(value: VirtualDesktopChannelRulesLog): any {
    return {
      ...extraProperties(value, [
        "actor",
        "after",
        "before",
        "organizationId",
        "outcome",
      ]),
      actor: value.actor,
      after: VirtualDesktopChannelRuleStateSerializer.serialize(value.after),
      before:
        value.before != null
          ? VirtualDesktopChannelRuleStateSerializer.serialize(value.before)
          : value.before,
      organization_id: value.organizationId,
      outcome:
        value.outcome != null
          ? VirtualDesktopChannelRulesOutcomeSerializer.serialize(value.outcome)
          : value.outcome,
    };
  },
};
