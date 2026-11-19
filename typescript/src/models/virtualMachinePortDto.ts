// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachinePortProtocol,
  VirtualMachinePortProtocolSerializer,
} from "./virtualMachinePortProtocol.js";
/** One port a virtual machine serves. */
export interface VirtualMachinePortDto {
  /** Port the guest listens on. */
  containerPort: number;
  /** Name of the port, unique within the VM, e.g. `ssh`. */
  name: string;
  protocol?: (VirtualMachinePortProtocol | (string & {})) | null | undefined;
}

/** Converts `VirtualMachinePortDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachinePortDtoSerializer = {
  parse(json: any, path = "$"): VirtualMachinePortDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["container_port", "name", "protocol"]),
      containerPort: decodeInteger(json["container_port"], path, "container_port"),
      name: decodeString(json["name"], path, "name"),
      protocol:
        json["protocol"] != null
          ? VirtualMachinePortProtocolSerializer.parse(
              json["protocol"],
              decodePath(path, "protocol")
            )
          : json["protocol"],
    };
  },

  serialize(value: VirtualMachinePortDto): any {
    return {
      ...extraProperties(value, ["containerPort", "name", "protocol"]),
      container_port: value.containerPort,
      name: value.name,
      protocol:
        value.protocol != null
          ? VirtualMachinePortProtocolSerializer.serialize(value.protocol)
          : value.protocol,
    };
  },
};
