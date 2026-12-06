// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** Who holds a role, by kind. */
export interface RoleHolders {
  groups: number;
  serviceAccounts: number;
  users: number;
  /** Holders that got the role through an approved access request. */
  viaRequests: number;
}

/** Converts `RoleHolders` values from (`parse`) and to (`serialize`) their JSON form. */
export const RoleHoldersSerializer = {
  parse(json: any, path = "$"): RoleHolders {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["groups", "service_accounts", "users", "via_requests"]),
      groups: decodeInteger(json["groups"], path, "groups"),
      serviceAccounts: decodeInteger(json["service_accounts"], path, "service_accounts"),
      users: decodeInteger(json["users"], path, "users"),
      viaRequests: decodeInteger(json["via_requests"], path, "via_requests"),
    };
  },

  serialize(value: RoleHolders): any {
    return {
      ...extraProperties(value, ["groups", "serviceAccounts", "users", "viaRequests"]),
      groups: value.groups,
      service_accounts: value.serviceAccounts,
      users: value.users,
      via_requests: value.viaRequests,
    };
  },
};
