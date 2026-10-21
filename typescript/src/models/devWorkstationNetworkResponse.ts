// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** Wire shape of `DevWorkstation.spec.network`. */
export interface DevWorkstationNetworkResponse {
  allowlists: string[];
  egressProfile: string;
  extraFqdns: string[];
  llmProviders: string[];
}

/** Converts `DevWorkstationNetworkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DevWorkstationNetworkResponseSerializer = {
  parse(json: any, path = "$"): DevWorkstationNetworkResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowlists",
        "egress_profile",
        "extra_fqdns",
        "llm_providers",
      ]),
      allowlists: decodeList(
        json["allowlists"],
        path,
        "allowlists",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      egressProfile: decodeString(json["egress_profile"], path, "egress_profile"),
      extraFqdns: decodeList(
        json["extra_fqdns"],
        path,
        "extra_fqdns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      llmProviders: decodeList(
        json["llm_providers"],
        path,
        "llm_providers",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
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
