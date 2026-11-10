// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HarborStorageBudget,
  HarborStorageBudgetSerializer,
} from "./harborStorageBudget.js";
/** A harbor's storage budget. */
export interface HarborBudgetResponse {
  budget: HarborStorageBudget;
  harborId: string;
  /** The environment's slug. */
  harborSlug: string;
  updatedAt: Date;
  /** Who wrote the budget last (`user:<id>` or `serviceaccount:<id>`). */
  updatedBy: string;
}

/** Converts `HarborBudgetResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborBudgetResponseSerializer = {
  parse(json: any, path = "$"): HarborBudgetResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "harbor_id",
        "harbor_slug",
        "updated_at",
        "updated_by",
      ]),
      budget: HarborStorageBudgetSerializer.parse(
        json["budget"],
        decodePath(path, "budget")
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      harborSlug: decodeString(json["harbor_slug"], path, "harbor_slug"),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      updatedBy: decodeString(json["updated_by"], path, "updated_by"),
    };
  },

  serialize(value: HarborBudgetResponse): any {
    return {
      ...extraProperties(value, [
        "budget",
        "harborId",
        "harborSlug",
        "updatedAt",
        "updatedBy",
      ]),
      budget: HarborStorageBudgetSerializer.serialize(value.budget),
      harbor_id: value.harborId,
      harbor_slug: value.harborSlug,
      updated_at: value.updatedAt,
      updated_by: value.updatedBy,
    };
  },
};
