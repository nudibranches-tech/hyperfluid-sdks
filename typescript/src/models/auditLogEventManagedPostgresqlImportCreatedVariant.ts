// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ManagedPostgresqlImportCreatedLog,
  ManagedPostgresqlImportCreatedLogSerializer,
} from "./managedPostgresqlImportCreatedLog.js";
/**
 * A principal started loading a staged dump into a managed PostgreSQL
 * instance. Recorded because the import replays arbitrary SQL as the
 * chosen database role, which is a write no other trail attributes to a
 * person.
 */
export interface AuditLogEventManagedPostgresqlImportCreatedVariant {
  data: ManagedPostgresqlImportCreatedLog;
  type: "managed_postgresql_import_created";
}

/** Converts `AuditLogEventManagedPostgresqlImportCreatedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventManagedPostgresqlImportCreatedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventManagedPostgresqlImportCreatedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: ManagedPostgresqlImportCreatedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "managed_postgresql_import_created")
          : "managed_postgresql_import_created",
    };
  },

  serialize(value: AuditLogEventManagedPostgresqlImportCreatedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: ManagedPostgresqlImportCreatedLogSerializer.serialize(value.data),
      type: value.type ?? "managed_postgresql_import_created",
    };
  },
};
