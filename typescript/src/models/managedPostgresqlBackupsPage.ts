// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): ManagedPostgresqlBackupsPage {
    return {
      ...extraProperties(json, ["data", "limit", "page", "total"]),
      data: json["data"].map((item: any) =>
        ManagedPostgresqlBackupResponseSerializer.parse(item)
      ),
      limit: json["limit"],
      page: json["page"],
      total: json["total"],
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
