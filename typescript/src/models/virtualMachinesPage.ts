// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type VirtualMachineResponse,
  VirtualMachineResponseSerializer,
} from "./virtualMachineResponse.js";
/**
 * One page of virtual machines, plus the total matching the same filters so the
 * console can render a page count.
 */
export interface VirtualMachinesPage {
  data: VirtualMachineResponse[];
  limit: number;
  page: number;
  /** Rows matching the filters across every page. */
  total: number;
}

/** Converts `VirtualMachinesPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachinesPageSerializer = {
  parse(json: any, path = "$"): VirtualMachinesPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        VirtualMachineResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: VirtualMachinesPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        VirtualMachineResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
