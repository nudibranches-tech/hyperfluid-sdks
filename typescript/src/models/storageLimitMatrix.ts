// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type HarborBudgetView, HarborBudgetViewSerializer } from "./harborBudgetView.js";
import { type StorageLimitCell, StorageLimitCellSerializer } from "./storageLimitCell.js";
import { type VolumeProduct, VolumeProductSerializer } from "./volumeProduct.js";
/** The matrix of one organization. */
export interface StorageLimitMatrix {
  /**
   * Every backend a row is shown for, in order: the cluster's backends,
   * then any other backend a limit or a volume names.
   */
  backends: string[];
  cells: StorageLimitCell[];
  /** One entry per budgeted harbor. */
  harbors: HarborBudgetView[];
  organizationId: string;
  /** The products counted in storage limits. */
  products: (VolumeProduct | (string & {}))[];
  /**
   * GiB of volumes whose backend is not resolved yet (a legacy class, or a
   * row the operator has not registered). They count in every level that
   * names no backend.
   */
  unplacedGib: number;
}

/** Converts `StorageLimitMatrix` values from (`parse`) and to (`serialize`) their JSON form. */
export const StorageLimitMatrixSerializer = {
  parse(json: any, path = "$"): StorageLimitMatrix {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "backends",
        "cells",
        "harbors",
        "organization_id",
        "products",
        "unplaced_gib",
      ]),
      backends: decodeList(
        json["backends"],
        path,
        "backends",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      cells: decodeList(json["cells"], path, "cells", (item: any, p: string, i: number) =>
        StorageLimitCellSerializer.parse(item, decodePath(p, i))
      ),
      harbors: decodeList(
        json["harbors"],
        path,
        "harbors",
        (item: any, p: string, i: number) =>
          HarborBudgetViewSerializer.parse(item, decodePath(p, i))
      ),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      products: decodeList(
        json["products"],
        path,
        "products",
        (item: any, p: string, i: number) =>
          VolumeProductSerializer.parse(item, decodePath(p, i))
      ),
      unplacedGib: decodeInteger(json["unplaced_gib"], path, "unplaced_gib"),
    };
  },

  serialize(value: StorageLimitMatrix): any {
    return {
      ...extraProperties(value, [
        "backends",
        "cells",
        "harbors",
        "organizationId",
        "products",
        "unplacedGib",
      ]),
      backends: value.backends,
      cells: value.cells.map((item: any) => StorageLimitCellSerializer.serialize(item)),
      harbors: value.harbors.map((item: any) =>
        HarborBudgetViewSerializer.serialize(item)
      ),
      organization_id: value.organizationId,
      products: value.products.map((item: any) =>
        VolumeProductSerializer.serialize(item)
      ),
      unplaced_gib: value.unplacedGib,
    };
  },
};
