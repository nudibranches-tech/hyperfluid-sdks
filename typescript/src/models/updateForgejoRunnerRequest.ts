// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/**
 * Partial update of a Forgejo runner. Every field is optional; an absent field leaves the current
 * value untouched.
 */
export interface UpdateForgejoRunnerRequest {
  egress?: WorkloadEgress | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /**
   * Replacement registration labels. An empty list clears them (the runner
   * then only accepts jobs without a label constraint).
   */
  labels?: string[] | null | undefined;
  /** New replica count; must be at least 1. */
  replicas?: number | null | undefined;
  /** Replacement runner image. An empty string returns the runner to the platform default. */
  runnerImage?: string | null | undefined;
}

/** Converts `UpdateForgejoRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateForgejoRunnerRequestSerializer = {
  parse(json: any, path = "$"): UpdateForgejoRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "flavor",
        "labels",
        "replicas",
        "runner_image",
      ]),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      flavor:
        json["flavor"] != null
          ? RunnerFlavorDtoSerializer.parse(json["flavor"], decodePath(path, "flavor"))
          : json["flavor"],
      labels:
        json["labels"] != null
          ? decodeList(
              json["labels"],
              path,
              "labels",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["labels"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      runnerImage:
        json["runner_image"] != null
          ? decodeString(json["runner_image"], path, "runner_image")
          : json["runner_image"],
    };
  },

  serialize(value: UpdateForgejoRunnerRequest): any {
    return {
      ...extraProperties(value, [
        "egress",
        "flavor",
        "labels",
        "replicas",
        "runnerImage",
      ]),
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      flavor:
        value.flavor != null
          ? RunnerFlavorDtoSerializer.serialize(value.flavor)
          : value.flavor,
      labels: value.labels,
      replicas: value.replicas,
      runner_image: value.runnerImage,
    };
  },
};
