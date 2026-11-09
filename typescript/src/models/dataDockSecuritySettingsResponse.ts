// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DataAccessBaseline,
  DataAccessBaselineSerializer,
} from "./dataAccessBaseline.js";
/** Response for datadock security settings. */
export interface DataDockSecuritySettingsResponse {
  columnLabelMatching: boolean;
  contextualRestrictionsEnabled: boolean;
  createdAt: Date;
  dataAccessBaseline?: (DataAccessBaseline | (string & {})) | null | undefined;
  dataDockId: string;
  officeHoursEnabled?: boolean | null | undefined;
  readOnlyMode: boolean;
  rlsEnabledCatalogs: string[];
  rlsEnabledSchemas: string[];
  rlsEnabledTables: string[];
  rlsLabelColumn: string;
  sensitivityEnforcement: boolean;
  tableLabelMatching: boolean;
  updatedAt: Date;
}

/** Converts `DataDockSecuritySettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const DataDockSecuritySettingsResponseSerializer = {
  parse(json: any, path = "$"): DataDockSecuritySettingsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "created_at",
        "data_access_baseline",
        "data_dock_id",
        "office_hours_enabled",
        "read_only_mode",
        "rls_enabled_catalogs",
        "rls_enabled_schemas",
        "rls_enabled_tables",
        "rls_label_column",
        "sensitivity_enforcement",
        "table_label_matching",
        "updated_at",
      ]),
      columnLabelMatching: decodeBoolean(
        json["column_label_matching"],
        path,
        "column_label_matching"
      ),
      contextualRestrictionsEnabled: decodeBoolean(
        json["contextual_restrictions_enabled"],
        path,
        "contextual_restrictions_enabled"
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      dataAccessBaseline:
        json["data_access_baseline"] != null
          ? DataAccessBaselineSerializer.parse(
              json["data_access_baseline"],
              decodePath(path, "data_access_baseline")
            )
          : json["data_access_baseline"],
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      officeHoursEnabled:
        json["office_hours_enabled"] != null
          ? decodeBoolean(json["office_hours_enabled"], path, "office_hours_enabled")
          : json["office_hours_enabled"],
      readOnlyMode: decodeBoolean(json["read_only_mode"], path, "read_only_mode"),
      rlsEnabledCatalogs: decodeList(
        json["rls_enabled_catalogs"],
        path,
        "rls_enabled_catalogs",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      rlsEnabledSchemas: decodeList(
        json["rls_enabled_schemas"],
        path,
        "rls_enabled_schemas",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      rlsEnabledTables: decodeList(
        json["rls_enabled_tables"],
        path,
        "rls_enabled_tables",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      rlsLabelColumn: decodeString(json["rls_label_column"], path, "rls_label_column"),
      sensitivityEnforcement: decodeBoolean(
        json["sensitivity_enforcement"],
        path,
        "sensitivity_enforcement"
      ),
      tableLabelMatching: decodeBoolean(
        json["table_label_matching"],
        path,
        "table_label_matching"
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: DataDockSecuritySettingsResponse): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "createdAt",
        "dataAccessBaseline",
        "dataDockId",
        "officeHoursEnabled",
        "readOnlyMode",
        "rlsEnabledCatalogs",
        "rlsEnabledSchemas",
        "rlsEnabledTables",
        "rlsLabelColumn",
        "sensitivityEnforcement",
        "tableLabelMatching",
        "updatedAt",
      ]),
      column_label_matching: value.columnLabelMatching,
      contextual_restrictions_enabled: value.contextualRestrictionsEnabled,
      created_at: value.createdAt,
      data_access_baseline:
        value.dataAccessBaseline != null
          ? DataAccessBaselineSerializer.serialize(value.dataAccessBaseline)
          : value.dataAccessBaseline,
      data_dock_id: value.dataDockId,
      office_hours_enabled: value.officeHoursEnabled,
      read_only_mode: value.readOnlyMode,
      rls_enabled_catalogs: value.rlsEnabledCatalogs,
      rls_enabled_schemas: value.rlsEnabledSchemas,
      rls_enabled_tables: value.rlsEnabledTables,
      rls_label_column: value.rlsLabelColumn,
      sensitivity_enforcement: value.sensitivityEnforcement,
      table_label_matching: value.tableLabelMatching,
      updated_at: value.updatedAt,
    };
  },
};
