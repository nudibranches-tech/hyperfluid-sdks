// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TrinoResourceGroups,
  TrinoResourceGroupsSerializer,
} from "./trinoResourceGroups.js";

export interface DataDockResourceGroupsResponse {
  /**
   * Name of the platform-owned group that catches every query no user
   * selector matched.
   *
   * Surfaced so the console can render it as a fixed, non-removable last
   * row. A query matching no selector is REFUSED by Trino, not left
   * ungrouped, so a UI that hides this is a UI in which a user can build a
   * configuration that rejects traffic without ever seeing why.
   */
  catchAllGroup: string;
  resourceGroups?: TrinoResourceGroups | null | undefined;
}

/** Converts `DataDockResourceGroupsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockResourceGroupsResponseSerializer = {
  parse(json: any, path = "$"): DataDockResourceGroupsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catch_all_group", "resource_groups"]),
      catchAllGroup: decodeString(json["catch_all_group"], path, "catch_all_group"),
      resourceGroups:
        json["resource_groups"] != null
          ? TrinoResourceGroupsSerializer.parse(
              json["resource_groups"],
              decodePath(path, "resource_groups")
            )
          : json["resource_groups"],
    };
  },

  serialize(value: DataDockResourceGroupsResponse): any {
    return {
      ...extraProperties(value, ["catchAllGroup", "resourceGroups"]),
      catch_all_group: value.catchAllGroup,
      resource_groups:
        value.resourceGroups != null
          ? TrinoResourceGroupsSerializer.serialize(value.resourceGroups)
          : value.resourceGroups,
    };
  },
};
