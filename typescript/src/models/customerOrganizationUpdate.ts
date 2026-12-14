// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type OrganizationPolicies,
  OrganizationPoliciesSerializer,
} from "./organizationPolicies.js";

export interface CustomerOrganizationUpdate {
  domains?: string[] | null | undefined;
  name?: string | null | undefined;
  policies?: OrganizationPolicies | null | undefined;
}

/** Converts `CustomerOrganizationUpdate` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomerOrganizationUpdateSerializer = {
  parse(json: any, path = "$"): CustomerOrganizationUpdate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["domains", "name", "policies"]),
      domains:
        json["domains"] != null
          ? decodeList(
              json["domains"],
              path,
              "domains",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["domains"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      policies:
        json["policies"] != null
          ? OrganizationPoliciesSerializer.parse(
              json["policies"],
              decodePath(path, "policies")
            )
          : json["policies"],
    };
  },

  serialize(value: CustomerOrganizationUpdate): any {
    return {
      ...extraProperties(value, ["domains", "name", "policies"]),
      domains: value.domains,
      name: value.name,
      policies:
        value.policies != null
          ? OrganizationPoliciesSerializer.serialize(value.policies)
          : value.policies,
    };
  },
};
