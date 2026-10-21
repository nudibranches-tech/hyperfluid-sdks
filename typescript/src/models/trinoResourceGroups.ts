// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type TrinoResourceGroup,
  TrinoResourceGroupSerializer,
} from "./trinoResourceGroup.js";
import {
  type TrinoResourceGroupSelector,
  TrinoResourceGroupSelectorSerializer,
} from "./trinoResourceGroupSelector.js";
/** Resource groups and the ordered selectors that assign queries to them. */
export interface TrinoResourceGroups {
  /**
   * Groups, addressed by dotted path. A group whose name contains a dot
   * declares its parent: `global.batch` is a sub-group of `global`.
   */
  groups?: TrinoResourceGroup[] | undefined;
  /**
   * Selectors, in evaluation order. Trino takes the first that matches, so
   * this order is the configuration and must be preserved verbatim.
   */
  selectors?: TrinoResourceGroupSelector[] | undefined;
}

/** Converts `TrinoResourceGroups` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrinoResourceGroupsSerializer = {
  parse(json: any, path = "$"): TrinoResourceGroups {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["groups", "selectors"]),
      groups:
        json["groups"] != null
          ? decodeList(
              json["groups"],
              path,
              "groups",
              (item: any, p: string, i: number) =>
                TrinoResourceGroupSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      selectors:
        json["selectors"] != null
          ? decodeList(
              json["selectors"],
              path,
              "selectors",
              (item: any, p: string, i: number) =>
                TrinoResourceGroupSelectorSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: TrinoResourceGroups): any {
    return {
      ...extraProperties(value, ["groups", "selectors"]),
      groups:
        value.groups != null
          ? value.groups.map((item: any) => TrinoResourceGroupSerializer.serialize(item))
          : undefined,
      selectors:
        value.selectors != null
          ? value.selectors.map((item: any) =>
              TrinoResourceGroupSelectorSerializer.serialize(item)
            )
          : undefined,
    };
  },
};
