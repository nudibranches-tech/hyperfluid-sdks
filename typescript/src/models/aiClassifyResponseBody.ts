// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AiClassifyResponseBody {
    return {
      ...extraProperties(json, ["classified_count", "failed_count", "results"]),
      classifiedCount: json["classified_count"],
      failedCount: json["failed_count"],
      results: json["results"].map((item: any) =>
        AiClassificationResultResponseSerializer.parse(item)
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
