// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import { type CatalogueMode, CatalogueModeSerializer } from "./catalogueMode.js";
import {
  type VolumeBackendDefault,
  VolumeBackendDefaultSerializer,
} from "./volumeBackendDefault.js";
import {
  type VolumeBackendView,
  VolumeBackendViewSerializer,
} from "./volumeBackendView.js";
/** What `GET …/volume-backends` answers. */
export interface VolumeBackendListing {
  catalogue: CatalogueMode | (string & {});
  default?: VolumeBackendDefault | null | undefined;
  /**
   * The backends granted to the organization (in the harbor, when one is
   * named) that fit the product (any product when none is named), by id.
   */
  items: VolumeBackendView[];
}

/** Converts `VolumeBackendListing` values from (`parse`) and to (`serialize`) their JSON form. */
export const VolumeBackendListingSerializer = {
  parse(json: any, path = "$"): VolumeBackendListing {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["catalogue", "default", "items"]),
      catalogue: CatalogueModeSerializer.parse(
        json["catalogue"],
        decodePath(path, "catalogue")
      ),
      default:
        json["default"] != null
          ? VolumeBackendDefaultSerializer.parse(
              json["default"],
              decodePath(path, "default")
            )
          : json["default"],
      items: decodeList(json["items"], path, "items", (item: any, p: string, i: number) =>
        VolumeBackendViewSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: VolumeBackendListing): any {
    return {
      ...extraProperties(value, ["catalogue", "default", "items"]),
      catalogue: CatalogueModeSerializer.serialize(value.catalogue),
      default:
        value.default != null
          ? VolumeBackendDefaultSerializer.serialize(value.default)
          : value.default,
      items: value.items.map((item: any) => VolumeBackendViewSerializer.serialize(item)),
    };
  },
};
