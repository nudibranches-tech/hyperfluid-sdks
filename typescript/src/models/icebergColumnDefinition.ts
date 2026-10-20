// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/** Column definition for table creation */
export interface IcebergColumnDefinition {
  comment?: string | null | undefined;
  dataType: string;
  name: string;
  nullable: boolean;
}

/** Converts `IcebergColumnDefinition` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergColumnDefinitionSerializer = {
  parse(json: any, path = "$"): IcebergColumnDefinition {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment", "data_type", "name", "nullable"]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      dataType: decodeString(json["data_type"], path, "data_type"),
      name: decodeString(json["name"], path, "name"),
      nullable: decodeBoolean(json["nullable"], path, "nullable"),
    };
  },

  serialize(value: IcebergColumnDefinition): any {
    return {
      ...extraProperties(value, ["comment", "dataType", "name", "nullable"]),
      comment: value.comment,
      data_type: value.dataType,
      name: value.name,
      nullable: value.nullable,
    };
  },
};
