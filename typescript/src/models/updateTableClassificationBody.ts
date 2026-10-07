// this file is @generated
import { extraProperties } from "../json.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Request to update a table classification. */
export interface UpdateTableClassificationBody {
  complianceTags?: string[] | null | undefined;
  sensitivity?: SensitivityLevel | null | undefined;
}

/** Converts `UpdateTableClassificationBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateTableClassificationBodySerializer = {
  parse(json: any): UpdateTableClassificationBody {
    return {
      ...extraProperties(json, ["compliance_tags", "sensitivity"]),
      complianceTags: json["compliance_tags"],
      sensitivity:
        json["sensitivity"] != null
          ? SensitivityLevelSerializer.parse(json["sensitivity"])
          : json["sensitivity"],
    };
  },

  serialize(value: UpdateTableClassificationBody): any {
    return {
      ...extraProperties(value, ["complianceTags", "sensitivity"]),
      compliance_tags: value.complianceTags,
      sensitivity:
        value.sensitivity != null
          ? SensitivityLevelSerializer.serialize(value.sensitivity)
          : value.sensitivity,
    };
  },
};
