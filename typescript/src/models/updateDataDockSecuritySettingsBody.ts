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
/** Request to update datadock security settings. */
export interface UpdateDataDockSecuritySettingsBody {
  columnLabelMatching?: boolean | null | undefined;
  contextualRestrictionsEnabled?: boolean | null | undefined;
  dataAccessBaseline?: DataAccessBaseline | null | undefined;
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
  parse(json: any, path = "$"): UpdateDataDockSecuritySettingsBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "column_label_matching",
        "contextual_restrictions_enabled",
        "data_access_baseline",
        "office_hours_override",
        "read_only_mode",
        "rls_enabled_catalogs",
        "rls_enabled_schemas",
        "rls_enabled_tables",
        "rls_label_column",
        "sensitivity_enforcement",
        "table_label_matching",
      ]),
      columnLabelMatching:
        json["column_label_matching"] != null
          ? decodeBoolean(json["column_label_matching"], path, "column_label_matching")
          : json["column_label_matching"],
      contextualRestrictionsEnabled:
        json["contextual_restrictions_enabled"] != null
          ? decodeBoolean(
              json["contextual_restrictions_enabled"],
              path,
              "contextual_restrictions_enabled"
            )
          : json["contextual_restrictions_enabled"],
      dataAccessBaseline:
        json["data_access_baseline"] != null
          ? DataAccessBaselineSerializer.parse(
              json["data_access_baseline"],
              decodePath(path, "data_access_baseline")
            )
          : json["data_access_baseline"],
      officeHoursOverride:
        json["office_hours_override"] != null
          ? decodeString(json["office_hours_override"], path, "office_hours_override")
          : json["office_hours_override"],
      readOnlyMode:
        json["read_only_mode"] != null
          ? decodeBoolean(json["read_only_mode"], path, "read_only_mode")
          : json["read_only_mode"],
      rlsEnabledCatalogs:
        json["rls_enabled_catalogs"] != null
          ? decodeList(
              json["rls_enabled_catalogs"],
              path,
              "rls_enabled_catalogs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["rls_enabled_catalogs"],
      rlsEnabledSchemas:
        json["rls_enabled_schemas"] != null
          ? decodeList(
              json["rls_enabled_schemas"],
              path,
              "rls_enabled_schemas",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["rls_enabled_schemas"],
      rlsEnabledTables:
        json["rls_enabled_tables"] != null
          ? decodeList(
              json["rls_enabled_tables"],
              path,
              "rls_enabled_tables",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["rls_enabled_tables"],
      rlsLabelColumn:
        json["rls_label_column"] != null
          ? decodeString(json["rls_label_column"], path, "rls_label_column")
          : json["rls_label_column"],
      sensitivityEnforcement:
        json["sensitivity_enforcement"] != null
          ? decodeBoolean(
              json["sensitivity_enforcement"],
              path,
              "sensitivity_enforcement"
            )
          : json["sensitivity_enforcement"],
      tableLabelMatching:
        json["table_label_matching"] != null
          ? decodeBoolean(json["table_label_matching"], path, "table_label_matching")
          : json["table_label_matching"],
    };
  },

  serialize(value: UpdateDataDockSecuritySettingsBody): any {
    return {
      ...extraProperties(value, [
        "columnLabelMatching",
        "contextualRestrictionsEnabled",
        "dataAccessBaseline",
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
      data_access_baseline:
        value.dataAccessBaseline != null
          ? DataAccessBaselineSerializer.serialize(value.dataAccessBaseline)
          : value.dataAccessBaseline,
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
