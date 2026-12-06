// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type AccessLine, AccessLineSerializer } from "./accessLine.js";
import { type InventoryCounts, InventoryCountsSerializer } from "./inventoryCounts.js";
/** One page of the inventory. */
export interface AccessInventoryPage {
  counts: InventoryCounts;
  lines: AccessLine[];
  /** Pass it back as `cursor` for the next page; absent on the last. */
  nextCursor?: string | null | undefined;
  /** Distinct people among those lines. */
  people: number;
  /** Distinct service accounts among those lines. */
  serviceAccounts: number;
  /** Lines that answer the filter, over every page. */
  total: number;
}

/** Converts `AccessInventoryPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessInventoryPageSerializer = {
  parse(json: any, path = "$"): AccessInventoryPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "counts",
        "lines",
        "next_cursor",
        "people",
        "service_accounts",
        "total",
      ]),
      counts: InventoryCountsSerializer.parse(json["counts"], decodePath(path, "counts")),
      lines: decodeList(json["lines"], path, "lines", (item: any, p: string, i: number) =>
        AccessLineSerializer.parse(item, decodePath(p, i))
      ),
      nextCursor:
        json["next_cursor"] != null
          ? decodeString(json["next_cursor"], path, "next_cursor")
          : json["next_cursor"],
      people: decodeInteger(json["people"], path, "people"),
      serviceAccounts: decodeInteger(json["service_accounts"], path, "service_accounts"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: AccessInventoryPage): any {
    return {
      ...extraProperties(value, [
        "counts",
        "lines",
        "nextCursor",
        "people",
        "serviceAccounts",
        "total",
      ]),
      counts: InventoryCountsSerializer.serialize(value.counts),
      lines: value.lines.map((item: any) => AccessLineSerializer.serialize(item)),
      next_cursor: value.nextCursor,
      people: value.people,
      service_accounts: value.serviceAccounts,
      total: value.total,
    };
  },
};
