// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type DataAccessBaseline,
  DataAccessBaselineSerializer,
} from "./dataAccessBaseline.js";
/** Response for effective security settings. */
export interface EffectiveSecuritySettingsResponse {
  columnLabelMatching: boolean;
  contextualRestrictionsEnabled: boolean;
  dataAccessBaseline: DataAccessBaseline | (string & {});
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
  parse(json: any, path = "$"): EffectiveSecuritySettingsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "data_access_baseline",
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
      dataAccessBaseline: DataAccessBaselineSerializer.parse(
        json["data_access_baseline"],
        decodePath(path, "data_access_baseline")
      ),
      officeHoursEnabled: decodeBoolean(
        json["office_hours_enabled"],
        path,
        "office_hours_enabled"
      ),
      officeHoursEndUtc:
        json["office_hours_end_utc"] != null
          ? decodeString(json["office_hours_end_utc"], path, "office_hours_end_utc")
          : json["office_hours_end_utc"],
      officeHoursStartUtc:
        json["office_hours_start_utc"] != null
          ? decodeString(json["office_hours_start_utc"], path, "office_hours_start_utc")
          : json["office_hours_start_utc"],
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
      zeroTrustMode: decodeBoolean(json["zero_trust_mode"], path, "zero_trust_mode"),
    };
  },

  serialize(value: EffectiveSecuritySettingsResponse): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "dataAccessBaseline",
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
      data_access_baseline: DataAccessBaselineSerializer.serialize(
        value.dataAccessBaseline
      ),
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
