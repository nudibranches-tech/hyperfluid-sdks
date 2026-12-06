// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * How many lines answer each question, over the lines the environment and
 * principal filters keep, whatever the filter of the page.
 */
export interface InventoryCounts {
  changedWithoutRequest: number;
  directOutsideGroups: number;
  endingIn7Days: number;
  rolesChangedSinceRequest: number;
  sensitiveHolders: number;
}

/** Converts `InventoryCounts` values from (`parse`) and to (`serialize`) their JSON form. */
export const InventoryCountsSerializer = {
  parse(json: any, path = "$"): InventoryCounts {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "changed_without_request",
        "direct_outside_groups",
        "ending_in_7_days",
        "roles_changed_since_request",
        "sensitive_holders",
      ]),
      changedWithoutRequest: decodeInteger(
        json["changed_without_request"],
        path,
        "changed_without_request"
      ),
      directOutsideGroups: decodeInteger(
        json["direct_outside_groups"],
        path,
        "direct_outside_groups"
      ),
      endingIn7Days: decodeInteger(json["ending_in_7_days"], path, "ending_in_7_days"),
      rolesChangedSinceRequest: decodeInteger(
        json["roles_changed_since_request"],
        path,
        "roles_changed_since_request"
      ),
      sensitiveHolders: decodeInteger(
        json["sensitive_holders"],
        path,
        "sensitive_holders"
      ),
    };
  },

  serialize(value: InventoryCounts): any {
    return {
      ...extraProperties(value, [
        "changedWithoutRequest",
        "directOutsideGroups",
        "endingIn7Days",
        "rolesChangedSinceRequest",
        "sensitiveHolders",
      ]),
      changed_without_request: value.changedWithoutRequest,
      direct_outside_groups: value.directOutsideGroups,
      ending_in_7_days: value.endingIn7Days,
      roles_changed_since_request: value.rolesChangedSinceRequest,
      sensitive_holders: value.sensitiveHolders,
    };
  },
};
