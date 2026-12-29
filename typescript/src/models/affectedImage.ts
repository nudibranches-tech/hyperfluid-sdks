// this file is @generated
import { extraProperties, pickProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";
import { type ExportedImage, ExportedImageSerializer } from "./exportedImage.js";
/** An image a vulnerability was found in. */
export interface AffectedImage extends ExportedImage {
  /**
   * Where in the image the package was found: a lockfile, a binary or the
   * operating system layer.
   */
  targets: string[];
}

/** Converts `AffectedImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const AffectedImageSerializer = {
  parse(json: any, path = "$"): AffectedImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "targets",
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
      targets: decodeList(
        json["targets"],
        path,
        "targets",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
    };
  },

  serialize(value: AffectedImage): any {
    return {
      ...extraProperties(value, [
        "targets",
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
      targets: value.targets,
    };
  },
};
