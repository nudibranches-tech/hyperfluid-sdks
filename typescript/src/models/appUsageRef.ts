// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Reference to a ContainerApp that has a custom domain under this apex.
 *
 * Populated by walking the org namespace's ContainerApps and matching FQDNs that
 * fall under the apex. Empty in list responses; populated on detail.
 */
export interface AppUsageRef {
  /** Console DB id of the ContainerApp. `None` before the operator's first reconcile. */
  containerAppId?: string | null | undefined;
  /** Specific FQDN under this apex declared on the ContainerApp's `customDomains`. */
  fqdn: string;
  /** Container app slug (also the CRD name in the org namespace). */
  name: string;
}

/** Converts `AppUsageRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppUsageRefSerializer = {
  parse(json: any, path = "$"): AppUsageRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["containerAppId", "fqdn", "name"]),
      containerAppId:
        json["containerAppId"] != null
          ? decodeString(json["containerAppId"], path, "containerAppId")
          : json["containerAppId"],
      fqdn: decodeString(json["fqdn"], path, "fqdn"),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: AppUsageRef): any {
    return {
      ...extraProperties(value, ["containerAppId", "fqdn", "name"]),
      containerAppId: value.containerAppId,
      fqdn: value.fqdn,
      name: value.name,
    };
  },
};
