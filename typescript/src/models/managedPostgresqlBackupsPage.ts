// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type ManagedPostgresqlBackupResponse,
  ManagedPostgresqlBackupResponseSerializer,
} from "./managedPostgresqlBackupResponse.js";

export interface ManagedPostgresqlBackupsPage {
  data: ManagedPostgresqlBackupResponse[];
  limit: number;
  page: number;
  total: number;
}

/** Converts `ManagedPostgresqlBackupsPage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ManagedPostgresqlBackupsPageSerializer = {
  parse(json: any, path = "$"): ManagedPostgresqlBackupsPage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        ManagedPostgresqlBackupResponseSerializer.parse(item, decodePath(p, i))
      ),
      limit: decodeInteger(json["limit"], path, "limit"),
      page: decodeInteger(json["page"], path, "page"),
      total: decodeInteger(json["total"], path, "total"),
    };
  },

  serialize(value: ManagedPostgresqlBackupsPage): any {
    return {
      ...extraProperties(value, ["data", "limit", "page", "total"]),
      data: value.data.map((item: any) =>
        ManagedPostgresqlBackupResponseSerializer.serialize(item)
      ),
      limit: value.limit,
      page: value.page,
      total: value.total,
    };
  },
};
