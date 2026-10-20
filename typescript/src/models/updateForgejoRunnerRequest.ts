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
/**
 * Partial update of a `ForgejoRunner` CR. Every field is optional; an absent
 * field leaves the current value untouched.
 */
export interface UpdateForgejoRunnerRequest {
  /** Replacement allow-list references. An empty list detaches them all. */
  allowlists?: string[] | null | undefined;
  /**
   * Replacement extra egress FQDNs. The platform registry host the console
   * injected at creation is always kept, so an empty list leaves only that.
   */
  extraEgressFqdns?: string[] | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /**
   * Replacement registration labels. An empty list clears them (the runner
   * then only accepts jobs without a label constraint).
   */
  labels?: string[] | null | undefined;
  /** New replica count; must be at least 1. */
  replicas?: number | null | undefined;
  /**
   * Replacement runner image. An empty string returns the runner to the
   * platform default, which is resolved at reconcile time.
   */
  runnerImage?: string | null | undefined;
}

/** Converts `UpdateForgejoRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateForgejoRunnerRequestSerializer = {
  parse(json: any, path = "$"): UpdateForgejoRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowlists",
        "extra_egress_fqdns",
        "flavor",
        "labels",
        "replicas",
        "runner_image",
      ]),
      allowlists:
        json["allowlists"] != null
          ? decodeList(
              json["allowlists"],
              path,
              "allowlists",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["allowlists"],
      extraEgressFqdns:
        json["extra_egress_fqdns"] != null
          ? decodeList(
              json["extra_egress_fqdns"],
              path,
              "extra_egress_fqdns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["extra_egress_fqdns"],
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
        "allowlists",
        "extraEgressFqdns",
        "flavor",
        "labels",
        "replicas",
        "runnerImage",
      ]),
      allowlists: value.allowlists,
      extra_egress_fqdns: value.extraEgressFqdns,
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
