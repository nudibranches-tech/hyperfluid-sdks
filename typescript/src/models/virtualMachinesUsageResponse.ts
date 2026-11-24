// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type VirtualMachineUsageDto,
  VirtualMachineUsageDtoSerializer,
} from "./virtualMachineUsageDto.js";
/** Usage of every virtual machine of an environment over a range. */
export interface VirtualMachinesUsageResponse {
  harborId: string;
  /** Wire form of the range (`"24h"`, …). */
  range: string;
  /**
   * One entry per VM that ran during the range, by name. A VM stopped all
   * along, or whose metrics are not collected yet, is absent.
   */
  virtualMachines: VirtualMachineUsageDto[];
}

/** Converts `VirtualMachinesUsageResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachinesUsageResponseSerializer = {
  parse(json: any, path = "$"): VirtualMachinesUsageResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["harbor_id", "range", "virtual_machines"]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      range: decodeString(json["range"], path, "range"),
      virtualMachines: decodeList(
        json["virtual_machines"],
        path,
        "virtual_machines",
        (item: any, p: string, i: number) =>
          VirtualMachineUsageDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VirtualMachinesUsageResponse): any {
    return {
      ...extraProperties(value, ["harborId", "range", "virtualMachines"]),
      harbor_id: value.harborId,
      range: value.range,
      virtual_machines: value.virtualMachines.map((item: any) =>
        VirtualMachineUsageDtoSerializer.serialize(item)
      ),
    };
  },
};
