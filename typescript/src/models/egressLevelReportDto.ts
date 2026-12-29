// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
/** What reading a level's own list left out. */
export interface EgressLevelReportDto {
  /** Entries that do not validate, or whose expiry cannot be read. */
  invalid: string[];
  /** References to a platform rule that does not exist or does not apply. */
  missingPlatformRules: string[];
  /** Entries the level above does not cover (they open nothing). */
  notCovered: string[];
}

/** Converts `EgressLevelReportDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressLevelReportDtoSerializer = {
  parse(json: any, path = "$"): EgressLevelReportDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["invalid", "missing_platform_rules", "not_covered"]),
      invalid: decodeList(
        json["invalid"],
        path,
        "invalid",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      missingPlatformRules: decodeList(
        json["missing_platform_rules"],
        path,
        "missing_platform_rules",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      notCovered: decodeList(
        json["not_covered"],
        path,
        "not_covered",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: EgressLevelReportDto): any {
    return {
      ...extraProperties(value, ["invalid", "missingPlatformRules", "notCovered"]),
      invalid: value.invalid,
      missing_platform_rules: value.missingPlatformRules,
      not_covered: value.notCovered,
    };
  },
};
