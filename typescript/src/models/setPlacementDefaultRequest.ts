// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlacementProduct, PlacementProductSerializer } from "./placementProduct.js";
/** Body of `PUT .../placement-groups/defaults`: one product at one level. */
export interface SetPlacementDefaultRequest {
  /**
   * The group, or `shared-pool`. Null clears the default: the next level
   * (organization, then platform) applies.
   */
  group?: string | null | undefined;
  /** Harbor id: a harbor-level default. Absent: organization level. */
  harbor?: string | null | undefined;
  product: PlacementProduct;
}

/** Converts `SetPlacementDefaultRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetPlacementDefaultRequestSerializer = {
  parse(json: any, path = "$"): SetPlacementDefaultRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["group", "harbor", "product"]),
      group:
        json["group"] != null
          ? decodeString(json["group"], path, "group")
          : json["group"],
      harbor:
        json["harbor"] != null
          ? decodeString(json["harbor"], path, "harbor")
          : json["harbor"],
      product: PlacementProductSerializer.parse(
        json["product"],
        decodePath(path, "product")
      ),
    };
  },

  serialize(value: SetPlacementDefaultRequest): any {
    return {
      ...extraProperties(value, ["group", "harbor", "product"]),
      group: value.group,
      harbor: value.harbor,
      product: PlacementProductSerializer.serialize(value.product),
    };
  },
};
