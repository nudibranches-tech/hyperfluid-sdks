// this file is @generated
import { extraProperties } from "../json.js";
/** Column definition for table creation */
export interface IcebergColumnDefinition {
  comment?: string | null | undefined;
  dataType: string;
  name: string;
  nullable: boolean;
}

/** Converts `IcebergColumnDefinition` values from (`parse`) and to (`serialize`) their JSON form. */
export const IcebergColumnDefinitionSerializer = {
  parse(json: any): IcebergColumnDefinition {
    return {
      ...extraProperties(json, ["comment", "data_type", "name", "nullable"]),
      comment: json["comment"],
      dataType: json["data_type"],
      name: json["name"],
      nullable: json["nullable"],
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
