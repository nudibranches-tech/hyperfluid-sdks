// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ExternalNetworkAttachment,
  ExternalNetworkAttachmentSerializer,
} from "./externalNetworkAttachment.js";
/**
 * The `network` object of a create or patch request. Only the external
 * networks live here; the other network fields of the request stay flat.
 */
export interface ContainerAppNetworkInput {
  /**
   * The external networks (ADR-0093) the app is attached to, with the
   * destinations of each it may reach. Needs `external_network:attach` on
   * the environment whenever it is set or changed. On create, absent or
   * empty means none. On patch, absent leaves the attachments untouched and
   * an empty list detaches every network. Refused with 422
   * `EXTERNAL_NETWORK_NOT_FOUND`, `EXTERNAL_NETWORK_NOT_ALLOWED`,
   * `EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED`, `EXTERNAL_NETWORK_DUPLICATE`
   * or `EXTERNAL_NETWORK_REQUIRES_KATA`.
   */
  externalNetworks?: ExternalNetworkAttachment[] | null | undefined;
}

/** Converts `ContainerAppNetworkInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const ContainerAppNetworkInputSerializer = {
  parse(json: any, path = "$"): ContainerAppNetworkInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["external_networks"]),
      externalNetworks:
        json["external_networks"] != null
          ? decodeList(
              json["external_networks"],
              path,
              "external_networks",
              (item: any, p: string, i: number) =>
                ExternalNetworkAttachmentSerializer.parse(item, decodePath(p, i))
            )
          : json["external_networks"],
    };
  },

  serialize(value: ContainerAppNetworkInput): any {
    return {
      ...extraProperties(value, ["externalNetworks"]),
      external_networks:
        value.externalNetworks != null
          ? value.externalNetworks.map((item: any) =>
              ExternalNetworkAttachmentSerializer.serialize(item)
            )
          : value.externalNetworks,
    };
  },
};
