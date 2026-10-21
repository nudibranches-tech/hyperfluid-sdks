// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AiClassificationResultResponse,
  AiClassificationResultResponseSerializer,
} from "./aiClassificationResultResponse.js";
/** Response for AI classification operation. */
export interface AiClassifyResponseBody {
  classifiedCount: number;
  failedCount: number;
  results: AiClassificationResultResponse[];
}

/** Converts `AiClassifyResponseBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiClassifyResponseBodySerializer = {
  parse(json: any, path = "$"): AiClassifyResponseBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["classified_count", "failed_count", "results"]),
      classifiedCount: decodeInteger(json["classified_count"], path, "classified_count"),
      failedCount: decodeInteger(json["failed_count"], path, "failed_count"),
      results: decodeList(
        json["results"],
        path,
        "results",
        (item: any, p: string, i: number) =>
          AiClassificationResultResponseSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AiClassifyResponseBody): any {
    return {
      ...extraProperties(value, ["classifiedCount", "failedCount", "results"]),
      classified_count: value.classifiedCount,
      failed_count: value.failedCount,
      results: value.results.map((item: any) =>
        AiClassificationResultResponseSerializer.serialize(item)
      ),
    };
  },
};
