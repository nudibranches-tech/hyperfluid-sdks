// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
/** Response for datadock security settings. */
export interface DataDockSecuritySettingsResponse {
  columnLabelMatching: boolean;
  contextualRestrictionsEnabled: boolean;
  createdAt: Date;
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
  parse(json: any): DataDockSecuritySettingsResponse {
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "created_at",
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
      columnLabelMatching: json["column_label_matching"],
      contextualRestrictionsEnabled: json["contextual_restrictions_enabled"],
      createdAt: parseDateTime(json["created_at"]),
      dataDockId: json["data_dock_id"],
      officeHoursEnabled: json["office_hours_enabled"],
      readOnlyMode: json["read_only_mode"],
      rlsEnabledCatalogs: json["rls_enabled_catalogs"],
      rlsEnabledSchemas: json["rls_enabled_schemas"],
      rlsEnabledTables: json["rls_enabled_tables"],
      rlsLabelColumn: json["rls_label_column"],
      sensitivityEnforcement: json["sensitivity_enforcement"],
      tableLabelMatching: json["table_label_matching"],
      updatedAt: parseDateTime(json["updated_at"]),
    };
  },

  serialize(value: DataDockSecuritySettingsResponse): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "createdAt",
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
