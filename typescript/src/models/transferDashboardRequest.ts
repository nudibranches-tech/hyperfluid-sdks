// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TransferDashboardRequest {
  /** OIDC user id of the new owner. */
  newOwnerId: string;
}

/** Converts `TransferDashboardRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransferDashboardRequestSerializer = {
  parse(json: any, path = "$"): TransferDashboardRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["new_owner_id"]),
      newOwnerId: decodeString(json["new_owner_id"], path, "new_owner_id"),
    };
  },

  serialize(value: TransferDashboardRequest): any {
    return {
      ...extraProperties(value, ["newOwnerId"]),
      new_owner_id: value.newOwnerId,
    };
  },
};
