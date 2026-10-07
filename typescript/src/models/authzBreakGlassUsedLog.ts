// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Audit payload for a break-glass bypass. One entry per authorized request that
 * resolved via the platform recovery subject.
 */
export interface AuthzBreakGlassUsedLog {
  /** The action that was allowed (`<resource_type>:<action>`). */
  action: string;
  /** Canonical HRN of the targeted resource. */
  resourceHrn: string;
  /** The break-glass subject that was used. */
  subject: string;
}

/** Converts `AuthzBreakGlassUsedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuthzBreakGlassUsedLogSerializer = {
  parse(json: any): AuthzBreakGlassUsedLog {
    return {
      ...extraProperties(json, ["action", "resource_hrn", "subject"]),
      action: json["action"],
      resourceHrn: json["resource_hrn"],
      subject: json["subject"],
    };
  },

  serialize(value: AuthzBreakGlassUsedLog): any {
    return {
      ...extraProperties(value, ["action", "resourceHrn", "subject"]),
      action: value.action,
      resource_hrn: value.resourceHrn,
      subject: value.subject,
    };
  },
};
