// this file is @generated
import { extraProperties } from "../json.js";
/**
 * Partial update of a workstation's egress network settings. Every field is
 * optional; only present fields are applied to the CR `spec.network`.
 */
export interface UpdateDevWorkstationNetworkRequest {
  /**
   * Replaces the workstation's referenced `EgressAllowlist` names when
   * present. Each must exist in the workstation's harbor namespace.
   */
  allowlists?: string[] | null | undefined;
  /** Egress allow-list profile: `default` | `restricted` | `extended`. */
  egressProfile?: string | null | undefined;
  /** Replaces the workstation's extra FQDNs when present. */
  extraFqdns?: string[] | null | undefined;
  /** Replaces the workstation's selected managed LLM providers when present. */
  llmProviders?: string[] | null | undefined;
}

/** Converts `UpdateDevWorkstationNetworkRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDevWorkstationNetworkRequestSerializer = {
  parse(json: any): UpdateDevWorkstationNetworkRequest {
    return {
      ...extraProperties(json, [
        "allowlists",
        "egress_profile",
        "extra_fqdns",
        "llm_providers",
      ]),
      allowlists: json["allowlists"],
      egressProfile: json["egress_profile"],
      extraFqdns: json["extra_fqdns"],
      llmProviders: json["llm_providers"],
    };
  },

  serialize(value: UpdateDevWorkstationNetworkRequest): any {
    return {
      ...extraProperties(value, [
        "allowlists",
        "egressProfile",
        "extraFqdns",
        "llmProviders",
      ]),
      allowlists: value.allowlists,
      egress_profile: value.egressProfile,
      extra_fqdns: value.extraFqdns,
      llm_providers: value.llmProviders,
    };
  },
};
