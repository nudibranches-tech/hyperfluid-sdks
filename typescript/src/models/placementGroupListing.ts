// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type PlacementGroupDefault,
  PlacementGroupDefaultSerializer,
} from "./placementGroupDefault.js";
import {
  type PlacementGroupOption,
  PlacementGroupOptionSerializer,
} from "./placementGroupOption.js";
import { type PlacementProduct, PlacementProductSerializer } from "./placementProduct.js";
import { type SpreadLevel, SpreadLevelSerializer } from "./spreadLevel.js";
/** The placements an organization may choose, for one harbor and product. */
export interface PlacementGroupListing {
  /**
   * The asked product takes a tenant choice (D8: virtual machines do,
   * dev workstations take their defaults only). `false` without a
   * product. The console shows its picker only when this is `true` and
   * there is more than one option (D5).
   */
  choiceAllowed: boolean;
  default?: PlacementGroupDefault | null | undefined;
  /** The shared pool first, then the groups by id. */
  items: PlacementGroupOption[];
  product?: (PlacementProduct | (string & {})) | null | undefined;
  spread: SpreadLevel | (string & {});
}

/** Converts `PlacementGroupListing` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlacementGroupListingSerializer = {
  parse(json: any, path = "$"): PlacementGroupListing {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "choice_allowed",
        "default",
        "items",
        "product",
        "spread",
      ]),
      choiceAllowed: decodeBoolean(json["choice_allowed"], path, "choice_allowed"),
      default:
        json["default"] != null
          ? PlacementGroupDefaultSerializer.parse(
              json["default"],
              decodePath(path, "default")
            )
          : json["default"],
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        PlacementGroupOptionSerializer.parse(item, decodePath(p, i))
      ),
      product:
        json["product"] != null
          ? PlacementProductSerializer.parse(json["product"], decodePath(path, "product"))
          : json["product"],
      spread: SpreadLevelSerializer.parse(json["spread"], decodePath(path, "spread")),
    };
  },

  serialize(value: PlacementGroupListing): any {
    return {
      ...extraProperties(value, [
        "choiceAllowed",
        "default",
        "items",
        "product",
        "spread",
      ]),
      choice_allowed: value.choiceAllowed,
      default:
        value.default != null
          ? PlacementGroupDefaultSerializer.serialize(value.default)
          : value.default,
      items: value.items.map((item: any) =>
        PlacementGroupOptionSerializer.serialize(item)
      ),
      product:
        value.product != null
          ? PlacementProductSerializer.serialize(value.product)
          : value.product,
      spread: SpreadLevelSerializer.serialize(value.spread),
    };
  },
};
