// this file is @generated
import { extraProperties } from "../json.js";

export interface MultipartPartUrl {
  partNumber: number;
  uploadUrl: string;
}

/** Converts `MultipartPartUrl` values from (`parse`) and to (`serialize`) their JSON form. */
export const MultipartPartUrlSerializer = {
  parse(json: any): MultipartPartUrl {
    return {
      ...extraProperties(json, ["part_number", "upload_url"]),
      partNumber: json["part_number"],
      uploadUrl: json["upload_url"],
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
