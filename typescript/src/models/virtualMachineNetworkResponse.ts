// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachinePortDto,
  VirtualMachinePortDtoSerializer,
} from "./virtualMachinePortDto.js";
import {
  type VirtualMachineServiceState,
  VirtualMachineServiceStateSerializer,
} from "./virtualMachineServiceState.js";
/** The network surface of a virtual machine. */
export interface VirtualMachineNetworkResponse {
  /** ClusterIP of the Service, once it is applied. */
  clusterIp?: string | null | undefined;
  /**
   * The ports the VM declares. Empty means none is declared: nothing in the
   * environment is promised to reach the VM.
   */
  ports: VirtualMachinePortDto[];
  /**
   * In-cluster DNS name of the Service, stable across restarts. Absent until
   * the operator has reported it.
   */
  serviceHost?: string | null | undefined;
  /**
   * Name of the ClusterIP Service in front of the VM (`vm-<name>`); absent
   * when the VM name is too long to name one.
   */
  serviceName?: string | null | undefined;
  serviceState: VirtualMachineServiceState | (string & {});
}

/** Converts `VirtualMachineNetworkResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineNetworkResponseSerializer = {
  parse(json: any, path = "$"): VirtualMachineNetworkResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "cluster_ip",
        "ports",
        "service_host",
        "service_name",
        "service_state",
      ]),
      clusterIp:
        json["cluster_ip"] != null
          ? decodeString(json["cluster_ip"], path, "cluster_ip")
          : json["cluster_ip"],
      ports: decodeList(json["ports"], path, "ports", (item: any, p: string, i: number) =>
        VirtualMachinePortDtoSerializer.parse(item, decodePath(p, i))
      ),
      serviceHost:
        json["service_host"] != null
          ? decodeString(json["service_host"], path, "service_host")
          : json["service_host"],
      serviceName:
        json["service_name"] != null
          ? decodeString(json["service_name"], path, "service_name")
          : json["service_name"],
      serviceState: VirtualMachineServiceStateSerializer.parse(
        json["service_state"],
        decodePath(path, "service_state")
      ),
    };
  },

  serialize(value: VirtualMachineNetworkResponse): any {
    return {
      ...extraProperties(value, [
        "clusterIp",
        "ports",
        "serviceHost",
        "serviceName",
        "serviceState",
      ]),
      cluster_ip: value.clusterIp,
      ports: value.ports.map((item: any) =>
        VirtualMachinePortDtoSerializer.serialize(item)
      ),
      service_host: value.serviceHost,
      service_name: value.serviceName,
      service_state: VirtualMachineServiceStateSerializer.serialize(value.serviceState),
    };
  },
};
