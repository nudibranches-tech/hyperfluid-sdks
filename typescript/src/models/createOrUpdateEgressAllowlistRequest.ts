// this file is @generated
import { extraProperties } from "../json.js";
/** Request body to create or fully replace an `EgressAllowlist`. */
export interface CreateOrUpdateEgressAllowlistRequest {
  description?: string | null | undefined;
  displayName?: string | null | undefined;
  /**
   * FQDNs a referencing workstation may reach. `1..=MAX_ALLOWLIST_FQDNS`
   * entries, each validated by `egress_rules::validate_fqdn`.
   */
  fqdns: string[];
  /**
   * Desired CRD name (must be a DNS-1123 label). When absent on create, the
   * server derives a slug from `display_name`. Ignored on update — the path
   * `{name}` is authoritative.
   */
  name?: string | null | undefined;
}

/** Converts `CreateOrUpdateEgressAllowlistRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateOrUpdateEgressAllowlistRequestSerializer = {
  parse(json: any): CreateOrUpdateEgressAllowlistRequest {
    return {
      ...extraProperties(json, ["description", "display_name", "fqdns", "name"]),
      description: json["description"],
      displayName: json["display_name"],
      fqdns: json["fqdns"],
      name: json["name"],
    };
  },

  serialize(value: CreateOrUpdateEgressAllowlistRequest): any {
    return {
      ...extraProperties(value, ["description", "displayName", "fqdns", "name"]),
      description: value.description,
      display_name: value.displayName,
      fqdns: value.fqdns,
      name: value.name,
    };
  },
};
