// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ExternalNetworkPodAddress,
  ExternalNetworkPodAddressSerializer,
} from "./externalNetworkPodAddress.js";
/**
 * Observed state of one attachment (`status.externalNetworks[]`), written by
 * the platform only.
 */
export interface ExternalNetworkAttachmentStatus {
  /**
   * `Attached`: whether the app is attached to the network. Its reason says why it is not, such
   * as `NetworkNotFound`, `EnvironmentNotAllowed`, `DestinationNotOffered` or `RangeExhausted`.
   */
  conditions?: { [key: string]: unknown }[] | null | undefined;
  network: string;
  /** Pods holding an address, as the agent's leases report. */
  pods?: ExternalNetworkPodAddress[] | null | undefined;
  /** The CIDR carved for the app. Absent until an allocation exists. */
  range?: string | null | undefined;
  /** Digest of the rules rendered in the NAD (`sha256:<hex>`). */
  rulesDigest?: string | null | undefined;
}

/** Converts `ExternalNetworkAttachmentStatus` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalNetworkAttachmentStatusSerializer = {
  parse(json: any, path = "$"): ExternalNetworkAttachmentStatus {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["conditions", "network", "pods", "range", "rulesDigest"]),
      conditions:
        json["conditions"] != null
          ? decodeList(
              json["conditions"],
              path,
              "conditions",
              (item: any, p: string, i: number) =>
                decodeMap(item, p, i, (entry: any) => entry)
            )
          : json["conditions"],
      network: decodeString(json["network"], path, "network"),
      pods:
        json["pods"] != null
          ? decodeList(json["pods"], path, "pods", (item: any, p: string, i: number) =>
              ExternalNetworkPodAddressSerializer.parse(item, decodePath(p, i))
            )
          : json["pods"],
      range:
        json["range"] != null
          ? decodeString(json["range"], path, "range")
          : json["range"],
      rulesDigest:
        json["rulesDigest"] != null
          ? decodeString(json["rulesDigest"], path, "rulesDigest")
          : json["rulesDigest"],
    };
  },

  serialize(value: ExternalNetworkAttachmentStatus): any {
    return {
      ...extraProperties(value, [
        "conditions",
        "network",
        "pods",
        "range",
        "rulesDigest",
      ]),
      conditions: value.conditions,
      network: value.network,
      pods:
        value.pods != null
          ? value.pods.map((item: any) =>
              ExternalNetworkPodAddressSerializer.serialize(item)
            )
          : value.pods,
      range: value.range,
      rulesDigest: value.rulesDigest,
    };
  },
};
