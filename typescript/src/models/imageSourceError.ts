// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ResolveFailureReason,
  ResolveFailureReasonSerializer,
} from "./resolveFailureReason.js";
/** Why a check produced no image. */
export interface ImageSourceError {
  message: string;
  reason: ResolveFailureReason | (string & {});
}

/** Converts `ImageSourceError` values from (`parse`) and to (`serialize`) their JSON form. */
export const ImageSourceErrorSerializer = {
  parse(json: any, path = "$"): ImageSourceError {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["message", "reason"]),
      message: decodeString(json["message"], path, "message"),
      reason: ResolveFailureReasonSerializer.parse(
        json["reason"],
        decodePath(path, "reason")
      ),
    };
  },

  serialize(value: ImageSourceError): any {
    return {
      ...extraProperties(value, ["message", "reason"]),
      message: value.message,
      reason: ResolveFailureReasonSerializer.serialize(value.reason),
    };
  },
};
