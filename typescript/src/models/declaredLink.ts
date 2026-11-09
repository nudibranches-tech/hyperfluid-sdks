// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ServiceLinkPort, ServiceLinkPortSerializer } from "./serviceLinkPort.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/** A ServiceLink edge, as surfaced on a workload's declared network view. */
export interface DeclaredLink {
  name: string;
  peerKind: WorkloadKind | (string & {});
  peerName: string;
  ports: ServiceLinkPort[];
  ready: boolean;
}

/** Converts `DeclaredLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const DeclaredLinkSerializer = {
  parse(json: any, path = "$"): DeclaredLink {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "peer_kind", "peer_name", "ports", "ready"]),
      name: decodeString(json["name"], path, "name"),
      peerKind: WorkloadKindSerializer.parse(
        json["peer_kind"],
        decodePath(path, "peer_kind")
      ),
      peerName: decodeString(json["peer_name"], path, "peer_name"),
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        ServiceLinkPortSerializer.parse(item, decodePath(p, i))
      ),
      ready: decodeBoolean(json["ready"], path, "ready"),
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
