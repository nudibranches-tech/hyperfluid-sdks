// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type HfDataType, HfDataTypeSerializer } from "./hfDataType.js";

export interface HfCollumn {
  dataType: HfDataType | (string & {});
  name: string;
}

/** Converts `HfCollumn` values from (`parse`) and to (`serialize`) their JSON form. */
export const HfCollumnSerializer = {
  parse(json: any, path = "$"): HfCollumn {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data_type", "name"]),
      dataType: HfDataTypeSerializer.parse(
        json["data_type"],
        decodePath(path, "data_type")
      ),
      name: decodeString(json["name"], path, "name"),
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
