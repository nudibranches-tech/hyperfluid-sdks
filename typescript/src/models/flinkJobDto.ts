// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeInteger, decodeObject, decodePath } from "../decode.js";
import { type FlinkJarDto, FlinkJarDtoSerializer } from "./flinkJarDto.js";
import { type FlinkSqlDto, FlinkSqlDtoSerializer } from "./flinkSqlDto.js";
import {
  type FlinkUpgradeModeDto,
  FlinkUpgradeModeDtoSerializer,
} from "./flinkUpgradeModeDto.js";
/** The job of an `application` deployment: exactly one of `jar` and `sql`. */
export interface FlinkJobDto {
  allowNonRestoredState?: boolean | null | undefined;
  jar?: FlinkJarDto | null | undefined;
  parallelism: number;
  sql?: FlinkSqlDto | null | undefined;
  upgradeMode?: FlinkUpgradeModeDto | null | undefined;
}

/** Converts `FlinkJobDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkJobDtoSerializer = {
  parse(json: any, path = "$"): FlinkJobDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_non_restored_state",
        "jar",
        "parallelism",
        "sql",
        "upgrade_mode",
      ]),
      allowNonRestoredState:
        json["allow_non_restored_state"] != null
          ? decodeBoolean(
              json["allow_non_restored_state"],
              path,
              "allow_non_restored_state"
            )
          : json["allow_non_restored_state"],
      jar:
        json["jar"] != null
          ? FlinkJarDtoSerializer.parse(json["jar"], decodePath(path, "jar"))
          : json["jar"],
      parallelism: decodeInteger(json["parallelism"], path, "parallelism"),
      sql:
        json["sql"] != null
          ? FlinkSqlDtoSerializer.parse(json["sql"], decodePath(path, "sql"))
          : json["sql"],
      upgradeMode:
        json["upgrade_mode"] != null
          ? FlinkUpgradeModeDtoSerializer.parse(
              json["upgrade_mode"],
              decodePath(path, "upgrade_mode")
            )
          : json["upgrade_mode"],
    };
  },

  serialize(value: FlinkJobDto): any {
    return {
      ...extraProperties(value, [
        "allowNonRestoredState",
        "jar",
        "parallelism",
        "sql",
        "upgradeMode",
      ]),
      allow_non_restored_state: value.allowNonRestoredState,
      jar: value.jar != null ? FlinkJarDtoSerializer.serialize(value.jar) : value.jar,
      parallelism: value.parallelism,
      sql: value.sql != null ? FlinkSqlDtoSerializer.serialize(value.sql) : value.sql,
      upgrade_mode:
        value.upgradeMode != null
          ? FlinkUpgradeModeDtoSerializer.serialize(value.upgradeMode)
          : value.upgradeMode,
    };
  },
};
