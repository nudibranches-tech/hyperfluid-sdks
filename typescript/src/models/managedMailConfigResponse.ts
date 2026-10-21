// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * Managed agent-mail availability (ADR-0027 / PRD-006). Contract with the
 * console wizard — keep this exact shape: `enabled` is always present,
 * `domain` is the platform mail domain (e.g. `"agents.acme-cloud.eu"`) and
 * `null` when managed mail is disabled.
 */
export interface ManagedMailConfigResponse {
  /**
   * Domain managed mailboxes are provisioned under. `null` iff `enabled`
   * is false.
   */
  domain?: string | null | undefined;
  /**
   * True when the platform is configured for managed mailboxes
   * (`HF_MAIL_DOMAIN` set on the console).
   */
  enabled: boolean;
}

/** Converts `ManagedMailConfigResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedMailConfigResponseSerializer = {
  parse(json: any, path = "$"): ManagedMailConfigResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["domain", "enabled"]),
      domain:
        json["domain"] != null
          ? decodeString(json["domain"], path, "domain")
          : json["domain"],
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
    };
  },

  serialize(value: ManagedMailConfigResponse): any {
    return {
      ...extraProperties(value, ["domain", "enabled"]),
      domain: value.domain,
      enabled: value.enabled,
    };
  },
};
