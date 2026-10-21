// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ForgejoRunnerStatusResponse,
  ForgejoRunnerStatusResponseSerializer,
} from "./forgejoRunnerStatusResponse.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import {
  type RunnerResourcesDto,
  RunnerResourcesDtoSerializer,
} from "./runnerResourcesDto.js";
/**
 * Response DTO for a `ForgejoRunner` CR, including live status fields for
 * polling in the UI.
 */
export interface ForgejoRunnerResponse {
  /** Names of the egress allow-lists attached to this runner. */
  allowlists: string[];
  /**
   * Extra egress FQDNs as stored on the CR, including the platform registry
   * host the console injects at creation.
   */
  extraEgressFqdns: string[];
  flavor: RunnerFlavorDto;
  /**
   * `metadata.generation` of the CR; compare with
   * `status.egress_observed_generation` to detect a pending network change.
   */
  generation?: number | null | undefined;
  /** Owning harbor UUID (from `spec.harbor_id`). */
  harborId: string;
  /** Runner registration labels (from `spec.labels`). */
  labels?: string[] | null | undefined;
  /** CR `metadata.name`. */
  name: string;
  /** Owning organization UUID (from `spec.organization_id`). */
  organizationId: string;
  /** Platform OCI registry host CI jobs push to (from `spec.registry_host`). */
  registryHost?: string | null | undefined;
  /** Configured replica count (from `spec.replicas`). */
  replicas: number;
  resources: RunnerResourcesDto;
  /** Runner container image (from `spec.runner_image`). */
  runnerImage?: string | null | undefined;
  status: ForgejoRunnerStatusResponse;
}

/** Converts `ForgejoRunnerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ForgejoRunnerResponseSerializer = {
  parse(json: any, path = "$"): ForgejoRunnerResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allowlists",
        "extra_egress_fqdns",
        "flavor",
        "generation",
        "harbor_id",
        "labels",
        "name",
        "organization_id",
        "registry_host",
        "replicas",
        "resources",
        "runner_image",
        "status",
      ]),
      allowlists: decodeList(
        json["allowlists"],
        path,
        "allowlists",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      extraEgressFqdns: decodeList(
        json["extra_egress_fqdns"],
        path,
        "extra_egress_fqdns",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      flavor: RunnerFlavorDtoSerializer.parse(json["flavor"], decodePath(path, "flavor")),
      generation:
        json["generation"] != null
          ? decodeInteger(json["generation"], path, "generation")
          : json["generation"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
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
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      registryHost:
        json["registry_host"] != null
          ? decodeString(json["registry_host"], path, "registry_host")
          : json["registry_host"],
      replicas: decodeInteger(json["replicas"], path, "replicas"),
      resources: RunnerResourcesDtoSerializer.parse(
        json["resources"],
        decodePath(path, "resources")
      ),
      runnerImage:
        json["runner_image"] != null
          ? decodeString(json["runner_image"], path, "runner_image")
          : json["runner_image"],
      status: ForgejoRunnerStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: ForgejoRunnerResponse): any {
    return {
      ...extraProperties(value, [
        "allowlists",
        "extraEgressFqdns",
        "flavor",
        "generation",
        "harborId",
        "labels",
        "name",
        "organizationId",
        "registryHost",
        "replicas",
        "resources",
        "runnerImage",
        "status",
      ]),
      allowlists: value.allowlists,
      extra_egress_fqdns: value.extraEgressFqdns,
      flavor: RunnerFlavorDtoSerializer.serialize(value.flavor),
      generation: value.generation,
      harbor_id: value.harborId,
      labels: value.labels,
      name: value.name,
      organization_id: value.organizationId,
      registry_host: value.registryHost,
      replicas: value.replicas,
      resources: RunnerResourcesDtoSerializer.serialize(value.resources),
      runner_image: value.runnerImage,
      status: ForgejoRunnerStatusResponseSerializer.serialize(value.status),
    };
  },
};
