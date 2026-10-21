// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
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
  /** Same-Harbor services task pods may reach (by kind + name). */
  inCluster?: AirflowInClusterLinkRequest[] | undefined;
}

/** Converts `AirflowEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowEgressRequestSerializer = {
  parse(json: any, path = "$"): AirflowEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists", "fqdns", "in_cluster"]),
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
      ...extraProperties(value, ["allowlists", "fqdns", "inCluster"]),
      allowlists: value.allowlists,
      fqdns: value.fqdns,
      in_cluster:
        value.inCluster != null
          ? value.inCluster.map((item: any) =>
              AirflowInClusterLinkRequestSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
