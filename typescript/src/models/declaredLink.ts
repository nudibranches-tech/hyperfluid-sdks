// this file is @generated
import { extraProperties } from "../json.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/** A ServiceLink edge, as surfaced on a workload's declared network view. */
export interface DeclaredLink {
  name: string;
  peerKind: WorkloadKind;
  peerName: string;
  ports: ServiceLinkPort[];
  ready: boolean;
}

/** Converts `DeclaredLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredLinkSerializer = {
  parse(json: any): DeclaredLink {
    return {
      ...extraProperties(json, ["name", "peer_kind", "peer_name", "ports", "ready"]),
      name: json["name"],
      peerKind: WorkloadKindSerializer.parse(json["peer_kind"]),
      peerName: json["peer_name"],
      ports: json["ports"].map((item: any) => ServiceLinkPortSerializer.parse(item)),
      ready: json["ready"],
    };
  },

  serialize(value: DeclaredLink): any {
    return {
      ...extraProperties(value, ["name", "peerKind", "peerName", "ports", "ready"]),
      name: value.name,
      peer_kind: WorkloadKindSerializer.serialize(value.peerKind),
      peer_name: value.peerName,
      ports: value.ports.map((item: any) => ServiceLinkPortSerializer.serialize(item)),
      ready: value.ready,
    };
  },
};
