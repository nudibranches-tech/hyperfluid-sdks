// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): WorkloadDetail {
    return {
      ...extraProperties(json, [
        "containers",
        "images",
        "network",
        "observed",
        "workload",
      ]),
      containers: json["containers"].map((item: any) =>
        ContainerRowSerializer.parse(item)
      ),
      images: json["images"].map((item: any) => ImageScanDetailSerializer.parse(item)),
      network: DeclaredNetworkSerializer.parse(json["network"]),
      observed: ObservedFlowsSerializer.parse(json["observed"]),
      workload: WorkloadRowSerializer.parse(json["workload"]),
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
