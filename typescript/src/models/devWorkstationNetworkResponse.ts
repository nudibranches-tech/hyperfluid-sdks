// this file is @generated
import { extraProperties } from "../json.js";
/** Wire shape of `DevWorkstation.spec.network`. */
export interface DevWorkstationNetworkResponse {
  allowlists: string[];
  egressProfile: string;
  extraFqdns: string[];
  llmProviders: string[];
}

/** Converts `DevWorkstationNetworkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationNetworkResponseSerializer = {
  parse(json: any): DevWorkstationNetworkResponse {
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

  serialize(value: DevWorkstationNetworkResponse): any {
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
