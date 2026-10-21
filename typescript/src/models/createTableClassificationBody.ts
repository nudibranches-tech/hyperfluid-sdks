// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SensitivityLevel, SensitivityLevelSerializer } from "./sensitivityLevel.js";
/** Request to create a table classification. */
export interface CreateTableClassificationBody {
  complianceTags?: string[] | undefined;
  dataDockId: string;
  sensitivity: SensitivityLevel;
  /** Fully qualified table name: "catalog.schema.table" */
  tableFqdn: string;
}

/** Converts `CreateTableClassificationBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateTableClassificationBodySerializer = {
  parse(json: any, path = "$"): CreateTableClassificationBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "compliance_tags",
        "data_dock_id",
        "sensitivity",
        "table_fqdn",
      ]),
      complianceTags:
        json["compliance_tags"] != null
          ? decodeList(
              json["compliance_tags"],
              path,
              "compliance_tags",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      dataDockId: decodeString(json["data_dock_id"], path, "data_dock_id"),
      sensitivity: SensitivityLevelSerializer.parse(
        json["sensitivity"],
        decodePath(path, "sensitivity")
      ),
      tableFqdn: decodeString(json["table_fqdn"], path, "table_fqdn"),
    };
  },

  serialize(value: CreateTableClassificationBody): any {
    return {
      ...extraProperties(value, [
        "complianceTags",
        "dataDockId",
        "sensitivity",
        "tableFqdn",
      ]),
      compliance_tags: value.complianceTags,
      data_dock_id: value.dataDockId,
      sensitivity: SensitivityLevelSerializer.serialize(value.sensitivity),
      table_fqdn: value.tableFqdn,
    };
  },
};
