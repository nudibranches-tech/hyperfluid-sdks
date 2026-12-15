// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type OrganizationConnection,
  OrganizationConnectionSerializer,
} from "./organizationConnection.js";
import {
  type OrganizationDomain,
  OrganizationDomainSerializer,
} from "./organizationDomain.js";
import {
  type OrganizationPolicies,
  OrganizationPoliciesSerializer,
} from "./organizationPolicies.js";

export interface PageCustomerOrganizationItemsItem {
  connection?: OrganizationConnection | null | undefined;
  domains: OrganizationDomain[];
  id: string;
  members: number;
  name: string;
  policies: OrganizationPolicies;
  slug: string;
}

/** Converts `PageCustomerOrganizationItemsItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PageCustomerOrganizationItemsItemSerializer = {
  parse(json: any, path = "$"): PageCustomerOrganizationItemsItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connection",
        "domains",
        "id",
        "members",
        "name",
        "policies",
        "slug",
      ]),
      connection:
        json["connection"] != null
          ? OrganizationConnectionSerializer.parse(
              json["connection"],
              decodePath(path, "connection")
            )
          : json["connection"],
      domains: decodeList(
        json["domains"],
        path,
        "domains",
        (item: any, p: string, i: number) =>
          OrganizationDomainSerializer.parse(item, decodePath(p, i))
      ),
      id: decodeString(json["id"], path, "id"),
      members: decodeInteger(json["members"], path, "members"),
      name: decodeString(json["name"], path, "name"),
      policies: OrganizationPoliciesSerializer.parse(
        json["policies"],
        decodePath(path, "policies")
      ),
      slug: decodeString(json["slug"], path, "slug"),
    };
  },

  serialize(value: PageCustomerOrganizationItemsItem): any {
    return {
      ...extraProperties(value, [
        "connection",
        "domains",
        "id",
        "members",
        "name",
        "policies",
        "slug",
      ]),
      connection:
        value.connection != null
          ? OrganizationConnectionSerializer.serialize(value.connection)
          : value.connection,
      domains: value.domains.map((item: any) =>
        OrganizationDomainSerializer.serialize(item)
      ),
      id: value.id,
      members: value.members,
      name: value.name,
      policies: OrganizationPoliciesSerializer.serialize(value.policies),
      slug: value.slug,
    };
  },
};
