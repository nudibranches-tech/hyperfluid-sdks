// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeMap, decodeObject } from "../decode.js";
/**
 * An org admin's budget for one harbor (`harbor_storage_budgets.budget`),
 * inside the organization's limits. GiB values, `-1` = unlimited, absent =
 * the harbor shares the organization's limits at that level.
 */
export interface HarborStorageBudget {
  /** GiB per backend id. */
  byBackend?: { [key: string]: number } | undefined;
  /** GiB per product. */
  byProduct?: { [key: string]: number } | undefined;
  /** GiB across every counted volume of the harbor. */
  totalGb?: number | null | undefined;
}

/** Converts `HarborStorageBudget` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborStorageBudgetSerializer = {
  parse(json: any, path = "$"): HarborStorageBudget {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["by_backend", "by_product", "total_gb"]),
      byBackend:
        json["by_backend"] != null
          ? decodeMap(
              json["by_backend"],
              path,
              "by_backend",
              (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
            )
          : undefined,
      byProduct:
        json["by_product"] != null
          ? decodeMap(
              json["by_product"],
              path,
              "by_product",
              (entry: any, p: string, key: string) => decodeInteger(entry, p, key)
            )
          : undefined,
      totalGb:
        json["total_gb"] != null
          ? decodeInteger(json["total_gb"], path, "total_gb")
          : json["total_gb"],
    };
  },

  serialize(value: HarborStorageBudget): any {
    return {
      ...extraProperties(value, ["byBackend", "byProduct", "totalGb"]),
      by_backend: value.byBackend,
      by_product: value.byProduct,
      total_gb: value.totalGb,
    };
  },
};
