// this file is @generated
import { extraProperties } from "../json.js";
/** Response for effective security settings. */
export interface EffectiveSecuritySettingsResponse {
  columnLabelMatching: boolean;
  contextualRestrictionsEnabled: boolean;
  officeHoursEnabled: boolean;
  officeHoursEndUtc?: string | null | undefined;
  officeHoursStartUtc?: string | null | undefined;
  readOnlyMode: boolean;
  rlsEnabledCatalogs: string[];
  rlsEnabledSchemas: string[];
  rlsEnabledTables: string[];
  rlsLabelColumn: string;
  sensitivityEnforcement: boolean;
  tableLabelMatching: boolean;
  zeroTrustMode: boolean;
}

/** Converts `EffectiveSecuritySettingsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EffectiveSecuritySettingsResponseSerializer = {
  parse(json: any): EffectiveSecuritySettingsResponse {
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "office_hours_enabled",
        "office_hours_end_utc",
        "office_hours_start_utc",
        "read_only_mode",
        "rls_enabled_catalogs",
        "rls_enabled_schemas",
        "rls_enabled_tables",
        "rls_label_column",
        "sensitivity_enforcement",
        "table_label_matching",
        "zero_trust_mode",
      ]),
      columnLabelMatching: json["column_label_matching"],
      contextualRestrictionsEnabled: json["contextual_restrictions_enabled"],
      officeHoursEnabled: json["office_hours_enabled"],
      officeHoursEndUtc: json["office_hours_end_utc"],
      officeHoursStartUtc: json["office_hours_start_utc"],
      readOnlyMode: json["read_only_mode"],
      rlsEnabledCatalogs: json["rls_enabled_catalogs"],
      rlsEnabledSchemas: json["rls_enabled_schemas"],
      rlsEnabledTables: json["rls_enabled_tables"],
      rlsLabelColumn: json["rls_label_column"],
      sensitivityEnforcement: json["sensitivity_enforcement"],
      tableLabelMatching: json["table_label_matching"],
      zeroTrustMode: json["zero_trust_mode"],
    };
  },

  serialize(value: EffectiveSecuritySettingsResponse): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "officeHoursEnabled",
        "officeHoursEndUtc",
        "officeHoursStartUtc",
        "readOnlyMode",
        "rlsEnabledCatalogs",
        "rlsEnabledSchemas",
        "rlsEnabledTables",
        "rlsLabelColumn",
        "sensitivityEnforcement",
        "tableLabelMatching",
        "zeroTrustMode",
      ]),
      column_label_matching: value.columnLabelMatching,
      contextual_restrictions_enabled: value.contextualRestrictionsEnabled,
      office_hours_enabled: value.officeHoursEnabled,
      office_hours_end_utc: value.officeHoursEndUtc,
      office_hours_start_utc: value.officeHoursStartUtc,
      read_only_mode: value.readOnlyMode,
      rls_enabled_catalogs: value.rlsEnabledCatalogs,
      rls_enabled_schemas: value.rlsEnabledSchemas,
      rls_enabled_tables: value.rlsEnabledTables,
      rls_label_column: value.rlsLabelColumn,
      sensitivity_enforcement: value.sensitivityEnforcement,
      table_label_matching: value.tableLabelMatching,
      zero_trust_mode: value.zeroTrustMode,
    };
  },
};
