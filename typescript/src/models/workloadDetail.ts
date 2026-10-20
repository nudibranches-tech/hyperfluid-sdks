// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type ContainerRow, ContainerRowSerializer } from "./containerRow.js";
import { type DeclaredNetwork, DeclaredNetworkSerializer } from "./declaredNetwork.js";
import { type ImageScanDetail, ImageScanDetailSerializer } from "./imageScanDetail.js";
import { type ObservedFlows, ObservedFlowsSerializer } from "./observedFlows.js";
import { type WorkloadRow, WorkloadRowSerializer } from "./workloadRow.js";

export interface WorkloadDetail {
  containers: ContainerRow[];
  images: ImageScanDetail[];
  network: DeclaredNetwork;
  observed: ObservedFlows;
  workload: WorkloadRow;
}

/** Converts `WorkloadDetail` values from (`parse`) and to (`serialize`) their JSON form. */
export const WorkloadDetailSerializer = {
  parse(json: any, path = "$"): WorkloadDetail {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "containers",
        "images",
        "network",
        "observed",
        "workload",
      ]),
      containers: decodeList(
        json["containers"],
        path,
        "containers",
        (item: any, p: string, i: number) =>
          ContainerRowSerializer.parse(item, decodePath(p, i))
      ),
      images: decodeList(
        json["images"],
        path,
        "images",
        (item: any, p: string, i: number) =>
          ImageScanDetailSerializer.parse(item, decodePath(p, i))
      ),
      network: DeclaredNetworkSerializer.parse(
        json["network"],
        decodePath(path, "network")
      ),
      observed: ObservedFlowsSerializer.parse(
        json["observed"],
        decodePath(path, "observed")
      ),
      workload: WorkloadRowSerializer.parse(
        json["workload"],
        decodePath(path, "workload")
      ),
    };
  },

  serialize(value: WorkloadDetail): any {
    return {
      ...extraProperties(value, [
        "containers",
        "images",
        "network",
        "observed",
        "workload",
      ]),
      containers: value.containers.map((item: any) =>
        ContainerRowSerializer.serialize(item)
      ),
      images: value.images.map((item: any) => ImageScanDetailSerializer.serialize(item)),
      network: DeclaredNetworkSerializer.serialize(value.network),
      observed: ObservedFlowsSerializer.serialize(value.observed),
      workload: WorkloadRowSerializer.serialize(value.workload),
    };
  },
};
