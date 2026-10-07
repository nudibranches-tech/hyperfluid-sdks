// this file is @generated
import { extraProperties } from "../json.js";
import { type HfDataType, HfDataTypeSerializer } from "./hfDataType.js";

export interface HfCollumn {
  dataType: HfDataType;
  name: string;
}

/** Converts `HfCollumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfCollumnSerializer = {
  parse(json: any): HfCollumn {
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: HfDataTypeSerializer.parse(json["data_type"]),
      name: json["name"],
    };
  },

  serialize(value: HfCollumn): any {
    return {
      ...extraProperties(value, ["dataType", "name"]),
      data_type: HfDataTypeSerializer.serialize(value.dataType),
      name: value.name,
    };
  },
};
