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
 * Request body for creating a `ForgejoRunner` CR.
 *
 * The forge coordinates (namespace, container-app label) are resolved
 * automatically from `harbor_id` via `resolve_forge`; the caller never
 * supplies them directly.
 */
export interface CreateForgejoRunnerRequest {
  /**
   * Names of this harbor's egress allow-lists (the same lists Dev
   * Workstations attach) whose FQDNs the runner may also reach.
   */
  allowlists?: string[] | undefined;
  /**
   * Extra FQDNs the runner's `CiliumNetworkPolicy` allows egress to,
   * beyond the mandatory set (in-cluster forge + console token endpoint).
   * Hostnames only (HTTPS/443), validated like a workstation's extra FQDNs.
   */
  extraEgressFqdns?: string[] | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /**
   * Forgejo runner labels assigned during registration
   * (e.g. `["ubuntu-latest", "docker"]`).  Determines which `runs-on:`
   * tags the runner accepts.
   */
  labels?: string[] | null | undefined;
  /**
   * CR name — must be a valid DNS-1123 label:
   * lowercase alphanumeric characters and hyphens only, 1–63 chars,
   * cannot start or end with a hyphen.
   */
  name: string;
  /** Number of runner pod replicas. Defaults to 1. */
  replicas?: number | null | undefined;
  /**
   * Runner container image. Defaults to the pinned Forgejo runner release
   * (`DEFAULT_RUNNER_IMAGE`). Override to pin a different tag or use a
   * custom image compatible with the Forgejo runner binary CLI.
   */
  runnerImage?: string | null | undefined;
}

/** Converts `CreateForgejoRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateForgejoRunnerRequestSerializer = {
  parse(json: any, path = "$"): CreateForgejoRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowlists",
        "extra_egress_fqdns",
        "flavor",
        "labels",
        "name",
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
          : undefined,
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
        "allowlists",
        "extraEgressFqdns",
        "flavor",
        "labels",
        "name",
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
      name: value.name,
      replicas: value.replicas,
      runner_image: value.runnerImage,
    };
  },
};
