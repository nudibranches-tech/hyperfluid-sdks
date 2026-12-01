// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type PlacementProduct, PlacementProductSerializer } from "./placementProduct.js";
/** One default of the organization. */
export interface PlacementDefaultItem {
  /**
   * The group's display name; null for the shared pool or a group that no
   * longer exists.
   */
  displayName?: string | null | undefined;
  /**
   * False when the platform's configuration declares it: only the
   * platform administrator changes it.
   */
  editable: boolean;
  /**
   * False when the organization may no longer use the group (revoked,
   * deleted): the resolver skips it and the next level applies.
   */
  effective: boolean;
  /** The group (`shared-pool` for the shared pool). */
  group: string;
  /** Harbor id; absent for the organization-level default. */
  harbor?: string | null | undefined;
  product: PlacementProduct | (string & {});
  sharedPool: boolean;
}

/** Converts `PlacementDefaultItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementDefaultItemSerializer = {
  parse(json: any, path = "$"): PlacementDefaultItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "display_name",
        "editable",
        "effective",
        "group",
        "harbor",
        "product",
        "shared_pool",
      ]),
      displayName:
        json["display_name"] != null
          ? decodeString(json["display_name"], path, "display_name")
          : json["display_name"],
      editable: decodeBoolean(json["editable"], path, "editable"),
      effective: decodeBoolean(json["effective"], path, "effective"),
      group: decodeString(json["group"], path, "group"),
      harbor:
        json["harbor"] != null
          ? decodeString(json["harbor"], path, "harbor")
          : json["harbor"],
      product: PlacementProductSerializer.parse(
        json["product"],
        decodePath(path, "product")
      ),
      sharedPool: decodeBoolean(json["shared_pool"], path, "shared_pool"),
    };
  },

  serialize(value: PlacementDefaultItem): any {
    return {
      ...extraProperties(value, [
        "displayName",
        "editable",
        "effective",
        "group",
        "harbor",
        "product",
        "sharedPool",
      ]),
      display_name: value.displayName,
      editable: value.editable,
      effective: value.effective,
      group: value.group,
      harbor: value.harbor,
      product: PlacementProductSerializer.serialize(value.product),
      shared_pool: value.sharedPool,
    };
  },
};
