// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type OrgSecurityPolicyState,
  OrgSecurityPolicyStateSerializer,
} from "./orgSecurityPolicyState.js";

export interface OrgSecurityPoliciesResponse {
  policies: OrgSecurityPolicyState[];
}

/** Converts `OrgSecurityPoliciesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrgSecurityPoliciesResponseSerializer = {
  parse(json: any, path = "$"): OrgSecurityPoliciesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["policies"]),
      policies: decodeList(
        json["policies"],
        path,
        "policies",
        (item: any, p: string, i: number) =>
          OrgSecurityPolicyStateSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: OrgSecurityPoliciesResponse): any {
    return {
      ...extraProperties(value, ["policies"]),
      policies: value.policies.map((item: any) =>
        OrgSecurityPolicyStateSerializer.serialize(item)
      ),
    };
  },
};
