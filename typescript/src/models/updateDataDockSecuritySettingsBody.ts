// this file is @generated
import { extraProperties } from "../json.js";
/** Request to update datadock security settings. */
export interface UpdateDataDockSecuritySettingsBody {
  columnLabelMatching?: boolean | null | undefined;
  contextualRestrictionsEnabled?: boolean | null | undefined;
  /** Office hours override: "inherit", "enabled", or "disabled" */
  officeHoursOverride?: string | null | undefined;
  readOnlyMode?: boolean | null | undefined;
  rlsEnabledCatalogs?: string[] | null | undefined;
  rlsEnabledSchemas?: string[] | null | undefined;
  rlsEnabledTables?: string[] | null | undefined;
  rlsLabelColumn?: string | null | undefined;
  sensitivityEnforcement?: boolean | null | undefined;
  tableLabelMatching?: boolean | null | undefined;
}

/** Converts `UpdateDataDockSecuritySettingsBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateDataDockSecuritySettingsBodySerializer = {
  parse(json: any): UpdateDataDockSecuritySettingsBody {
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "office_hours_override",
        "read_only_mode",
        "rls_enabled_catalogs",
        "rls_enabled_schemas",
        "rls_enabled_tables",
        "rls_label_column",
        "sensitivity_enforcement",
        "table_label_matching",
      ]),
      columnLabelMatching: json["column_label_matching"],
      contextualRestrictionsEnabled: json["contextual_restrictions_enabled"],
      officeHoursOverride: json["office_hours_override"],
      readOnlyMode: json["read_only_mode"],
      rlsEnabledCatalogs: json["rls_enabled_catalogs"],
      rlsEnabledSchemas: json["rls_enabled_schemas"],
      rlsEnabledTables: json["rls_enabled_tables"],
      rlsLabelColumn: json["rls_label_column"],
      sensitivityEnforcement: json["sensitivity_enforcement"],
      tableLabelMatching: json["table_label_matching"],
    };
  },

  serialize(value: UpdateDataDockSecuritySettingsBody): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "officeHoursOverride",
        "readOnlyMode",
        "rlsEnabledCatalogs",
        "rlsEnabledSchemas",
        "rlsEnabledTables",
        "rlsLabelColumn",
        "sensitivityEnforcement",
        "tableLabelMatching",
      ]),
      column_label_matching: value.columnLabelMatching,
      contextual_restrictions_enabled: value.contextualRestrictionsEnabled,
      office_hours_override: value.officeHoursOverride,
      read_only_mode: value.readOnlyMode,
      rls_enabled_catalogs: value.rlsEnabledCatalogs,
      rls_enabled_schemas: value.rlsEnabledSchemas,
      rls_enabled_tables: value.rlsEnabledTables,
      rls_label_column: value.rlsLabelColumn,
      sensitivity_enforcement: value.sensitivityEnforcement,
      table_label_matching: value.tableLabelMatching,
    };
  },
};
