// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): ManagedPostgresqlImportsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        ManagedPostgresqlImportResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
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
