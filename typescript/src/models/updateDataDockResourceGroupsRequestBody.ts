// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import {
  type TrinoResourceGroups,
  TrinoResourceGroupsSerializer,
} from "./trinoResourceGroups.js";

export interface UpdateDataDockResourceGroupsRequestBody {
  resourceGroups?: TrinoResourceGroups | null | undefined;
}

/** Converts `UpdateDataDockResourceGroupsRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockResourceGroupsRequestBodySerializer = {
  parse(json: any, path = "$"): UpdateDataDockResourceGroupsRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["resource_groups"]),
      resourceGroups:
        json["resource_groups"] != null
          ? TrinoResourceGroupsSerializer.parse(
              json["resource_groups"],
              decodePath(path, "resource_groups")
            )
          : json["resource_groups"],
    };
  },

  serialize(value: UpdateDataDockResourceGroupsRequestBody): any {
    return {
      ...extraProperties(value, ["resourceGroups"]),
      resource_groups:
        value.resourceGroups != null
          ? TrinoResourceGroupsSerializer.serialize(value.resourceGroups)
          : value.resourceGroups,
    };
  },
};
