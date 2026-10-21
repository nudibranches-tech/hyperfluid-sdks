// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Information about a completed part, used when finalizing multipart upload */
export interface CompletedPartInfo {
  /** ETag returned by S3 after uploading the part */
  eTag: string;
  /** Part number (1-indexed as per S3 API) */
  partNumber: number;
}

/** Converts `CompletedPartInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const CompletedPartInfoSerializer = {
  parse(json: any, path = "$"): CompletedPartInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["e_tag", "part_number"]),
      eTag: decodeString(json["e_tag"], path, "e_tag"),
      partNumber: decodeInteger(json["part_number"], path, "part_number"),
    };
  },

  serialize(value: CompletedPartInfo): any {
    return {
      ...extraProperties(value, ["eTag", "partNumber"]),
      e_tag: value.eTag,
      part_number: value.partNumber,
    };
  },
};
