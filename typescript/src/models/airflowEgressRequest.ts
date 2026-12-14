// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AirflowEgressHostRequest,
  AirflowEgressHostRequestSerializer,
} from "./airflowEgressHostRequest.js";
import {
  type AirflowInClusterLinkRequest,
  AirflowInClusterLinkRequestSerializer,
} from "./airflowInClusterLinkRequest.js";
/**
 * Egress an environment's task pods are granted **on top of** the fixed
 * platform baseline (Execution API, object store, Bifrost, DNS). The baseline
 * is not editable and never appears here.
 */
export interface AirflowEgressRequest {
  /**
   * Names of the harbor's egress allow-lists to attach — the same named
   * lists dev workstations and CI runners attach, managed on the harbor's
   * allow-lists screen. At most `MAX_ALLOWLISTS_PER_WORKLOAD`.
   */
  allowlists?: string[] | undefined;
  /**
   * Public FQDNs task pods may reach on 443 (`example.com`,
   * `*.example.org`). No IP literals, no bare wildcards; at most
   * `MAX_ALLOWLIST_FQDNS` entries.
   */
  fqdns?: string[] | undefined;
  /**
   * Public hosts task pods may reach on explicit TCP ports (1 to 5 per
   * host, at most `MAX_EGRESS_HOSTS` hosts). Each entry is refused with
   * `400 egress host refused: `` when its host is not public, names a
   * cluster service or a wildcard-IP DNS service, or a port is one of the
   * abuse ports 25, 23, 135-139, 445, 3389 (the message names the port and
   * why).
   *
   * On a `PATCH`, **absent keeps** the environment's current entries (a
   * client that predates the field never clears them) and `[]` clears them.
   * On a create, absent means none.
   */
  hosts?: AirflowEgressHostRequest[] | null | undefined;
  /** Same-Harbor services task pods may reach (by kind + name). */
  inCluster?: AirflowInClusterLinkRequest[] | undefined;
}

/** Converts `AirflowEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowEgressRequestSerializer = {
  parse(json: any, path = "$"): AirflowEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists", "fqdns", "hosts", "in_cluster"]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      fqdns:
        json["fqdns"] != null
          ? decodeList(json["fqdns"], path, "fqdns", (item: any, p: string, i: number) =>
              decodeString(item, p, i)
            )
          : undefined,
      hosts:
        json["hosts"] != null
          ? decodeList(json["hosts"], path, "hosts", (item: any, p: string, i: number) =>
              AirflowEgressHostRequestSerializer.parse(item, decodePath(p, i))
            )
          : json["hosts"],
      inCluster:
        json["in_cluster"] != null
          ? decodeList(
              json["in_cluster"],
              path,
              "in_cluster",
              (item: any, p: string, i: number) =>
                AirflowInClusterLinkRequestSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: AirflowEgressRequest): any {
    return {
      ...extraProperties(value, ["allowlists", "fqdns", "hosts", "inCluster"]),
      allowlists: value.allowlists,
      fqdns: value.fqdns,
      hosts:
        value.hosts != null
          ? value.hosts.map((item: any) =>
              AirflowEgressHostRequestSerializer.serialize(item)
            )
          : value.hosts,
      in_cluster:
        value.inCluster != null
          ? value.inCluster.map((item: any) =>
              AirflowInClusterLinkRequestSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
