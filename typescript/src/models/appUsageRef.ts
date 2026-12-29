// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Reference to a ContainerApp that has a custom domain under this apex. */
export interface AppUsageRef {
  /** Console id of the container app. Absent until the platform has registered it. */
  containerAppId?: string | null | undefined;
  /** Specific FQDN under this apex declared on the ContainerApp's `customDomains`. */
  fqdn: string;
  /** Slug of the container app. */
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
