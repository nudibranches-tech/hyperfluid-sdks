// this file is @generated
import { decodeString } from "../decode.js";
/** `canonical` is portable across Flink versions, `native` is faster and version-bound. */
export const FlinkSavepointFormatDto = {
  Canonical: "canonical",
  Native: "native",
} as const;
export type FlinkSavepointFormatDto =
  (typeof FlinkSavepointFormatDto)[keyof typeof FlinkSavepointFormatDto];

/** Converts `FlinkSavepointFormatDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const FlinkSavepointFormatDtoSerializer = {
  parse(json: any, path = "$"): FlinkSavepointFormatDto {
    return decodeString(json, path) as FlinkSavepointFormatDto;
  },

  serialize(value: FlinkSavepointFormatDto | (string & {})): any {
    return value;
  },
};
