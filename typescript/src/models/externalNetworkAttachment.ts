// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * One attachment of a container app to an external network
 * (`spec.network.externalNetworks[]`). Absent or empty list means none.
 */
export interface ExternalNetworkAttachment {
  /**
   * Names of the destinations of that network the app may reach. Absent or
   * empty: none, the app gets an address and reaches nothing.
   * Distinct: a list set, enforced by the apiserver at no CEL cost.
   */
  destinations?: string[] | undefined;
  /** `metadata.name` of the `ExternalNetwork`. */
  network: string;
}

/** Converts `ExternalNetworkAttachment` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalNetworkAttachmentSerializer = {
  parse(json: any, path = "$"): ExternalNetworkAttachment {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["destinations", "network"]),
      destinations:
        json["destinations"] != null
          ? decodeList(
              json["destinations"],
              path,
              "destinations",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      network: decodeString(json["network"], path, "network"),
    };
  },

  serialize(value: ExternalNetworkAttachment): any {
    return {
      ...extraProperties(value, ["destinations", "network"]),
      destinations: value.destinations,
      network: value.network,
    };
  },
};
