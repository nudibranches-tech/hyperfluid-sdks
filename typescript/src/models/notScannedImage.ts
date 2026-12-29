// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeObject, decodePath } from "../decode.js";
import { type ExportedImage, ExportedImageSerializer } from "./exportedImage.js";
import { type NotScannedReason, NotScannedReasonSerializer } from "./notScannedReason.js";
/** An image whose vulnerabilities are unknown. */
export interface NotScannedImage extends ExportedImage {
  reason: NotScannedReason | (string & {});
}

/** Converts `NotScannedImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const NotScannedImageSerializer = {
  parse(json: any, path = "$"): NotScannedImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "reason",
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      ...pickProperties(ExportedImageSerializer.parse(json, path), [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      reason: NotScannedReasonSerializer.parse(
        json["reason"],
        decodePath(path, "reason")
      ),
    };
  },

  serialize(value: NotScannedImage): any {
    return {
      ...extraProperties(value, [
        "reason",
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      ...pickProperties(ExportedImageSerializer.serialize(value), [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      reason: NotScannedReasonSerializer.serialize(value.reason),
    };
  },
};
