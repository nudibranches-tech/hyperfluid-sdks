// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface MultipartPartUrl {
  partNumber: number;
  uploadUrl: string;
}

/** Converts `MultipartPartUrl` values from (`parse`) and to (`serialize`) their JSON form. */
export const MultipartPartUrlSerializer = {
  parse(json: any, path = "$"): MultipartPartUrl {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part_number", "upload_url"]),
      partNumber: decodeInteger(json["part_number"], path, "part_number"),
      uploadUrl: decodeString(json["upload_url"], path, "upload_url"),
    };
  },

  serialize(value: MultipartPartUrl): any {
    return {
      ...extraProperties(value, ["partNumber", "uploadUrl"]),
      part_number: value.partNumber,
      upload_url: value.uploadUrl,
    };
  },
};
