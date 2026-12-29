// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/** Parts of the caller's open multipart transit upload to sign again. */
export interface SignArchivePartUrlsRequest {
  /** At most 100, each one a part prepare named. */
  partNumbers: number[];
  /** The multipart upload prepare started. */
  uploadId: string;
  /** The reservation prepare returned. */
  uploadOperationId: string;
}

/** Converts `SignArchivePartUrlsRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignArchivePartUrlsRequestSerializer = {
  parse(json: any, path = "$"): SignArchivePartUrlsRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["part_numbers", "upload_id", "upload_operation_id"]),
      partNumbers: decodeList(
        json["part_numbers"],
        path,
        "part_numbers",
        (item: any, p: string, i: number) => decodeInteger(item, p, i)
      ),
      uploadId: decodeString(json["upload_id"], path, "upload_id"),
      uploadOperationId: decodeString(
        json["upload_operation_id"],
        path,
        "upload_operation_id"
      ),
    };
  },

  serialize(value: SignArchivePartUrlsRequest): any {
    return {
      ...extraProperties(value, ["partNumbers", "uploadId", "uploadOperationId"]),
      part_numbers: value.partNumbers,
      upload_id: value.uploadId,
      upload_operation_id: value.uploadOperationId,
    };
  },
};
