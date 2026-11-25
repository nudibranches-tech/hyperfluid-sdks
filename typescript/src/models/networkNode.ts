// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type NetworkNodeKind, NetworkNodeKindSerializer } from "./networkNodeKind.js";

export interface NetworkNode {
  /**
   * External peers: the IP, the CIDR Cilium matched it to, and the DNS name
   * it was seen resolving to.
   */
  address?: string | null | undefined;
  /**
   * A peer of another organization, or one the caller may not see, drawn
   * without identity.
   */
  anonymous: boolean;
  cidr?: string | null | undefined;
  fqdn?: string | null | undefined;
  harborId?: string | null | undefined;
  /** Stable within the response; the `source` and `destination` of the edges. */
  id: string;
  kind: NetworkNodeKind | (string & {});
  /**
   * What to draw: the resource's name, the address (or DNS name) of an
   * external peer, the component's name.
   */
  label: string;
  /**
   * The console id of the resource, for its detail page. `None` for a kind
   * the console has no detail page for.
   */
  resourceId?: string | null | undefined;
  /**
   * The resource's kind, as the service links name it (`ContainerApp`,
   * `ManagedPostgreSQL`, `HfVirtualMachine`…).
   */
  resourceKind?: string | null | undefined;
  resourceName?: string | null | undefined;
}

/** Converts `NetworkNode` values from (`parse`) and to (`serialize`) their JSON form. */
export const NetworkNodeSerializer = {
  parse(json: any, path = "$"): NetworkNode {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "address",
        "anonymous",
        "cidr",
        "fqdn",
        "harbor_id",
        "id",
        "kind",
        "label",
        "resource_id",
        "resource_kind",
        "resource_name",
      ]),
      address:
        json["address"] != null
          ? decodeString(json["address"], path, "address")
          : json["address"],
      anonymous: decodeBoolean(json["anonymous"], path, "anonymous"),
      cidr:
        json["cidr"] != null ? decodeString(json["cidr"], path, "cidr") : json["cidr"],
      fqdn:
        json["fqdn"] != null ? decodeString(json["fqdn"], path, "fqdn") : json["fqdn"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      kind: NetworkNodeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label: decodeString(json["label"], path, "label"),
      resourceId:
        json["resource_id"] != null
          ? decodeString(json["resource_id"], path, "resource_id")
          : json["resource_id"],
      resourceKind:
        json["resource_kind"] != null
          ? decodeString(json["resource_kind"], path, "resource_kind")
          : json["resource_kind"],
      resourceName:
        json["resource_name"] != null
          ? decodeString(json["resource_name"], path, "resource_name")
          : json["resource_name"],
    };
  },

  serialize(value: NetworkNode): any {
    return {
      ...extraProperties(value, [
        "address",
        "anonymous",
        "cidr",
        "fqdn",
        "harborId",
        "id",
        "kind",
        "label",
        "resourceId",
        "resourceKind",
        "resourceName",
      ]),
      address: value.address,
      anonymous: value.anonymous,
      cidr: value.cidr,
      fqdn: value.fqdn,
      harbor_id: value.harborId,
      id: value.id,
      kind: NetworkNodeKindSerializer.serialize(value.kind),
      label: value.label,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      resource_name: value.resourceName,
    };
  },
};
