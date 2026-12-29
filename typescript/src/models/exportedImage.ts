// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";
/** One image a workload runs. */
export interface ExportedImage {
  /** Absent while the cluster has not resolved the image yet. */
  digest?: string | null | undefined;
  /** The environment's slug; absent for a workload outside any environment. */
  environment?: string | null | undefined;
  image: string;
  kind: WorkloadKind | (string & {});
  namespace: string;
  workload: string;
}

/** Converts `ExportedImage` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExportedImageSerializer = {
  parse(json: any, path = "$"): ExportedImage {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      digest:
        json["digest"] != null
          ? decodeString(json["digest"], path, "digest")
          : json["digest"],
      environment:
        json["environment"] != null
          ? decodeString(json["environment"], path, "environment")
          : json["environment"],
      image: decodeString(json["image"], path, "image"),
      kind: WorkloadKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      namespace: decodeString(json["namespace"], path, "namespace"),
      workload: decodeString(json["workload"], path, "workload"),
    };
  },

  serialize(value: ExportedImage): any {
    return {
      ...extraProperties(value, [
        "digest",
        "environment",
        "image",
        "kind",
        "namespace",
        "workload",
      ]),
      digest: value.digest,
      environment: value.environment,
      image: value.image,
      kind: WorkloadKindSerializer.serialize(value.kind),
      namespace: value.namespace,
      workload: value.workload,
    };
  },
};
