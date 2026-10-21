// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Request to update a table classification. */
export interface UpdateTableClassificationBody {
  complianceTags?: string[] | null | undefined;
  sensitivity?: SensitivityLevel | null | undefined;
}

/** Converts `UpdateTableClassificationBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateTableClassificationBodySerializer = {
  parse(json: any, path = "$"): UpdateTableClassificationBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["compliance_tags", "sensitivity"]),
      complianceTags:
        json["compliance_tags"] != null
          ? decodeList(
              json["compliance_tags"],
              path,
              "compliance_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["compliance_tags"],
      sensitivity:
        json["sensitivity"] != null
          ? SensitivityLevelSerializer.parse(
              json["sensitivity"],
              decodePath(path, "sensitivity")
            )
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
