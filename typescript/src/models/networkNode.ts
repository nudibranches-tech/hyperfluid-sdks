// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type NetworkNodeKind, NetworkNodeKindSerializer } from "./networkNodeKind.js";
import { type PlatformRole, PlatformRoleSerializer } from "./platformRole.js";

export interface NetworkNode {
  /**
   * External peers: the IP, the CIDR the network policy matched it to, and the DNS name it was
   * seen resolving to.
   */
  address?: string | null | undefined;
  /**
   * A peer of another organization, or one the caller may not see, drawn
   * without identity.
   */
  anonymous: boolean;
  cidr?: string | null | undefined;
  /**
   * Platform nodes only: a stable key of the component (`metrics_scraper`,
   * `kubelet`…), for translation. Unknown values are possible in later
   * releases: fall back to `display_name`.
   */
  component?: string | null | undefined;
  /**
   * Platform nodes only: an English human name ("Metrics scraper"), for
   * clients without i18n.
   */
  displayName?: string | null | undefined;
  /** Resource nodes only: the resource has an internet-facing endpoint. */
  exposed?: boolean | null | undefined;
  fqdn?: string | null | undefined;
  harborId?: string | null | undefined;
  /** Stable within the response; the `source` and `destination` of the edges. */
  id: string;
  /**
   * Platform nodes only: the raw identity as the lens subtitle shows it:
   * `reserved:host`, `<namespace>/<workload>`, `<namespace>/<Kind>/<name>`.
   */
  identity?: string | null | undefined;
  kind: NetworkNodeKind | (string & {});
  /**
   * What to draw: the resource's name, the address (or DNS name) of an
   * external peer, the component's name.
   */
  label: string;
  /**
   * Platform nodes only: the distinct raw pod identities folded into this
   * node; absent when there is one. Counts pods seen in the window, not live
   * replicas, and only rows stored under a pod name (before the write-time
   * normalisation): a row stored under its workload counts no pod.
   */
  replicas?: number | null | undefined;
  /**
   * The console id of the resource, for its detail page. Absent for a kind
   * the console has no detail page for.
   */
  resourceId?: string | null | undefined;
  /**
   * The resource's kind, as the service links name it (`ContainerApp`,
   * `ManagedPostgreSQL`, `HfVirtualMachine`…).
   */
  resourceKind?: string | null | undefined;
  resourceName?: string | null | undefined;
  role?: (PlatformRole | (string & {})) | null | undefined;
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
        "component",
        "display_name",
        "exposed",
        "fqdn",
        "harbor_id",
        "id",
        "identity",
        "kind",
        "label",
        "replicas",
        "resource_id",
        "resource_kind",
        "resource_name",
        "role",
      ]),
      address:
        json["address"] != null
          ? decodeString(json["address"], path, "address")
          : json["address"],
      anonymous: decodeBoolean(json["anonymous"], path, "anonymous"),
      cidr:
        json["cidr"] != null ? decodeString(json["cidr"], path, "cidr") : json["cidr"],
      component:
        json["component"] != null
          ? decodeString(json["component"], path, "component")
          : json["component"],
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      exposed:
        json["exposed"] != null
          ? decodeBoolean(json["exposed"], path, "exposed")
          : json["exposed"],
      fqdn:
        json["fqdn"] != null ? decodeString(json["fqdn"], path, "fqdn") : json["fqdn"],
      harborId:
        json["harbor_id"] != null
          ? decodeString(json["harbor_id"], path, "harbor_id")
          : json["harbor_id"],
      id: decodeString(json["id"], path, "id"),
      identity:
        json["identity"] != null
          ? decodeString(json["identity"], path, "identity")
          : json["identity"],
      kind: NetworkNodeKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      label: decodeString(json["label"], path, "label"),
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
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
      role:
        json["role"] != null
          ? PlatformRoleSerializer.parse(json["role"], decodePath(path, "role"))
          : json["role"],
    };
  },

  serialize(value: NetworkNode): any {
    return {
      ...extraProperties(value, [
        "address",
        "anonymous",
        "cidr",
        "component",
        "displayName",
        "exposed",
        "fqdn",
        "harborId",
        "id",
        "identity",
        "kind",
        "label",
        "replicas",
        "resourceId",
        "resourceKind",
        "resourceName",
        "role",
      ]),
      address: value.address,
      anonymous: value.anonymous,
      cidr: value.cidr,
      component: value.component,
      display_name: value.displayName,
      exposed: value.exposed,
      fqdn: value.fqdn,
      harbor_id: value.harborId,
      id: value.id,
      identity: value.identity,
      kind: NetworkNodeKindSerializer.serialize(value.kind),
      label: value.label,
      replicas: value.replicas,
      resource_id: value.resourceId,
      resource_kind: value.resourceKind,
      resource_name: value.resourceName,
      role:
        value.role != null ? PlatformRoleSerializer.serialize(value.role) : value.role,
    };
  },
};
