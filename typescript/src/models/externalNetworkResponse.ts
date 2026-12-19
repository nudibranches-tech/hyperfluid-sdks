// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ExternalDestinationResponse,
  ExternalDestinationResponseSerializer,
} from "./externalDestinationResponse.js";
/** An external network the environment may attach apps to. */
export interface ExternalNetworkResponse {
  description?: string | null | undefined;
  destinations: ExternalDestinationResponse[];
  displayName?: string | null | undefined;
  /** The network id: what `network.external_networks[].network` names. */
  name: string;
  /** Whether the platform declared the network usable now. */
  ready: boolean;
  /** The VLAN's IPv4 subnet. */
  subnet: string;
}

/** Converts `ExternalNetworkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExternalNetworkResponseSerializer = {
  parse(json: any, path = "$"): ExternalNetworkResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "destinations",
        "display_name",
        "name",
        "ready",
        "subnet",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      destinations: decodeList(
        json["destinations"],
        path,
        "destinations",
        (item: any, p: string, i: number) =>
          ExternalDestinationResponseSerializer.parse(item, decodePath(p, i))
      ),
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      name: decodeString(json["name"], path, "name"),
      ready: decodeBoolean(json["ready"], path, "ready"),
      subnet: decodeString(json["subnet"], path, "subnet"),
    };
  },

  serialize(value: ExternalNetworkResponse): any {
    return {
      ...extraProperties(value, [
        "description",
        "destinations",
        "displayName",
        "name",
        "ready",
        "subnet",
      ]),
      description: value.description,
      destinations: value.destinations.map((item: any) =>
        ExternalDestinationResponseSerializer.serialize(item)
      ),
      display_name: value.displayName,
      name: value.name,
      ready: value.ready,
      subnet: value.subnet,
    };
  },
};
