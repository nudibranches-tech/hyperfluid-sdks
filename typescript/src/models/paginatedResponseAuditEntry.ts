// this file is @generated
import { extraProperties } from "../json.js";
import {
  type PaginatedResponseAuditEntryDataItem,
  PaginatedResponseAuditEntryDataItemSerializer,
} from "./paginatedResponseAuditEntryDataItem.js";
import { type PaginationMeta, PaginationMetaSerializer } from "./paginationMeta.js";

export interface PaginatedResponseAuditEntry {
  data: PaginatedResponseAuditEntryDataItem[];
  meta: PaginationMeta;
}

/** Converts `PaginatedResponseAuditEntry` values from (`parse`) and to (`serialize`) their JSON form. */
export const PaginatedResponseAuditEntrySerializer = {
  parse(json: any): PaginatedResponseAuditEntry {
    return {
      ...extraProperties(json, ["data", "meta"]),
      data: json["data"].map((item: any) =>
        PaginatedResponseAuditEntryDataItemSerializer.parse(item)
      ),
      meta: PaginationMetaSerializer.parse(json["meta"]),
    };
  },

  serialize(value: PaginatedResponseAuditEntry): any {
    return {
      ...extraProperties(value, ["data", "meta"]),
      data: value.data.map((item: any) =>
        PaginatedResponseAuditEntryDataItemSerializer.serialize(item)
      ),
      meta: PaginationMetaSerializer.serialize(value.meta),
    };
  },
};
