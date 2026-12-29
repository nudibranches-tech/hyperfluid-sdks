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
/** Request body for creating a Forgejo runner. */
export interface CreateForgejoRunnerRequest {
  egress?: WorkloadEgress | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /**
   * Forgejo runner labels assigned during registration
   * (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
   * tags the runner accepts.
   */
  labels?: string[] | null | undefined;
  /**
   * Runner name, a valid DNS-1123 label:
   * lowercase alphanumeric characters and hyphens only, 1–63 chars,
   * cannot start or end with a hyphen.
   */
  name: string;
  /** Number of runner pod replicas. Defaults to 1. */
  replicas?: number | null | undefined;
  /**
   * Runner container image. Defaults to the pinned Forgejo runner release.
   * Override to pin a different tag or use a custom image compatible with the Forgejo runner binary CLI.
   */
  runnerImage?: string | null | undefined;
}

/** Converts `CreateForgejoRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateForgejoRunnerRequestSerializer = {
  parse(json: any, path = "$"): CreateForgejoRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "egress",
        "flavor",
        "labels",
        "name",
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
      name: decodeString(json["name"], path, "name"),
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

  serialize(value: CreateForgejoRunnerRequest): any {
    return {
      ...extraProperties(value, [
        "egress",
        "flavor",
        "labels",
        "name",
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
      name: value.name,
      replicas: value.replicas,
      runner_image: value.runnerImage,
    };
  },
};
