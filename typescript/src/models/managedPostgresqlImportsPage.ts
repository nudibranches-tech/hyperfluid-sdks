// this file is @generated
import { extraProperties } from "../json.js";
import {
  type ManagedPostgresqlImportResponse,
  ManagedPostgresqlImportResponseSerializer,
} from "./managedPostgresqlImportResponse.js";

export interface ManagedPostgresqlImportsPage {
  data: ManagedPostgresqlImportResponse[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `ManagedPostgresqlImportsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlImportsPageSerializer = {
  parse(json: any): ManagedPostgresqlImportsPage {
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: json["data"].map((item: any) =>
        ManagedPostgresqlImportResponseSerializer.parse(item)
      ),
      limit: json["limit"],
      page: json["page"],
      total: json["total"],
    };
  },

  serialize(value: ManagedPostgresqlImportsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        ManagedPostgresqlImportResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
