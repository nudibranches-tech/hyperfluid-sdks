// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type VirtualMachineUserResponse,
  VirtualMachineUserResponseSerializer,
} from "./virtualMachineUserResponse.js";
/**
 * One page of a VM's guest users, plus the total matching the same filters so
 * the console can render a page count.
 */
export interface VirtualMachineUsersPage {
  data: VirtualMachineUserResponse[];
  limit: number;
  page: number;
  /** Rows matching the filters across every page. */
  total: number;
}

/** Converts `VirtualMachineUsersPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const VirtualMachineUsersPageSerializer = {
  parse(json: any, path = "$"): VirtualMachineUsersPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        VirtualMachineUserResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: VirtualMachineUsersPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        VirtualMachineUserResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
