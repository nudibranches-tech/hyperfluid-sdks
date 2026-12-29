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
 * is not editable and never appears here. No host is named: what task pods
 * reach outside the cluster is the items of the attached egress lists.
 */
export interface AirflowEgressRequest {
  /**
   * Names of the environment's egress lists to attach — the same lists
   * every other workload of the environment attaches.
   */
  allowlists?: string[] | undefined;
  /** Same-Harbor services task pods may reach (by kind + name). */
  inCluster?: AirflowInClusterLinkRequest[] | undefined;
}

/** Converts `AirflowEgressRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AirflowEgressRequestSerializer = {
  parse(json: any, path = "$"): AirflowEgressRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["allowlists", "in_cluster"]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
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
      ...extraProperties(value, ["allowlists", "inCluster"]),
      allowlists: value.allowlists,
      in_cluster:
        value.inCluster != null
          ? value.inCluster.map((item: any) =>
              AirflowInClusterLinkRequestSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
