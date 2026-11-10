// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type HarborBudgetCell, HarborBudgetCellSerializer } from "./harborBudgetCell.js";
import {
  type HarborStorageBudget,
  HarborStorageBudgetSerializer,
} from "./harborStorageBudget.js";
/** A harbor's budget with its usage. */
export interface HarborBudgetView {
  budget: HarborStorageBudget;
  cells: HarborBudgetCell[];
  harborId: string;
  harborSlug: string;
}

/** Converts `HarborBudgetView` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborBudgetViewSerializer = {
  parse(json: any, path = "$"): HarborBudgetView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["budget", "cells", "harbor_id", "harbor_slug"]),
      budget: HarborStorageBudgetSerializer.parse(
        json["budget"],
        decodePath(path, "budget")
      ),
      cells: decodeList(json["cells"], path, "cells", (item: any, p: string, i: number) =>
        HarborBudgetCellSerializer.parse(item, decodePath(p, i))
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
    };
  },

  serialize(value: HarborBudgetView): any {
    return {
      ...extraProperties(value, ["budget", "cells", "harborId", "harborSlug"]),
      budget: HarborStorageBudgetSerializer.serialize(value.budget),
      cells: value.cells.map((item: any) => HarborBudgetCellSerializer.serialize(item)),
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
    };
  },
};
