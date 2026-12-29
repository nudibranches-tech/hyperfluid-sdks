// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubRunnerStatusResponse,
  GithubRunnerStatusResponseSerializer,
} from "./githubRunnerStatusResponse.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import {
  type RunnerResourcesDto,
  RunnerResourcesDtoSerializer,
} from "./runnerResourcesDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** A pool of GitHub runners, with its live status. */
export interface GithubRunnerResponse {
  /** Leaf name of the `GithubConnection` backing this pool. */
  connection: string;
  egress?: WorkloadEgress | null | undefined;
  flavor: RunnerFlavorDto;
  /**
   * GitHub config URL the scale set registers against
   * (`https://github.com/<org>` or `https://github.com/<owner>/<repo>`).
   */
  githubConfigUrl: string;
  harborId: string;
  maxRunners: number;
  minRunners: number;
  /**
   * Name of the pool. The `runs-on:` target is `status.runner_scale_set_name`, which the
   * platform derives from this.
   */
  name: string;
  organizationId: string;
  resources: RunnerResourcesDto;
  runnerGroup?: string | null | undefined;
  runnerImage?: string | null | undefined;
  /**
   * The `runs-on:` name this pool was explicitly given, or `null` when it
   * uses the derived one. This is the *configured* value — what a form
   * should round-trip; the name actually registered with GitHub is
   * `status.runner_scale_set_name`, which is set either way and is what a
   * workflow must use.
   */
  runsOn?: string | null | undefined;
  status: GithubRunnerStatusResponse;
}

/** Converts `GithubRunnerResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerResponseSerializer = {
  parse(json: any, path = "$"): GithubRunnerResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connection",
        "egress",
        "flavor",
        "github_config_url",
        "harbor_id",
        "max_runners",
        "min_runners",
        "name",
        "organization_id",
        "resources",
        "runner_group",
        "runner_image",
        "runs_on",
        "status",
      ]),
      connection: decodeString(json["connection"], path, "connection"),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      flavor: RunnerFlavorDtoSerializer.parse(json["flavor"], decodePath(path, "flavor")),
      githubConfigUrl: decodeString(json["github_config_url"], path, "github_config_url"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      maxRunners: decodeInteger(json["max_runners"], path, "max_runners"),
      minRunners: decodeInteger(json["min_runners"], path, "min_runners"),
      name: decodeString(json["name"], path, "name"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      resources: RunnerResourcesDtoSerializer.parse(
        json["resources"],
        decodePath(path, "resources")
      ),
      runnerGroup:
        json["runner_group"] != null
          ? decodeString(json["runner_group"], path, "runner_group")
          : json["runner_group"],
      runnerImage:
        json["runner_image"] != null
          ? decodeString(json["runner_image"], path, "runner_image")
          : json["runner_image"],
      runsOn:
        json["runs_on"] != null
          ? decodeString(json["runs_on"], path, "runs_on")
          : json["runs_on"],
      status: GithubRunnerStatusResponseSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
    };
  },

  serialize(value: GithubRunnerResponse): any {
    return {
      ...extraProperties(value, [
        "connection",
        "egress",
        "flavor",
        "githubConfigUrl",
        "harborId",
        "maxRunners",
        "minRunners",
        "name",
        "organizationId",
        "resources",
        "runnerGroup",
        "runnerImage",
        "runsOn",
        "status",
      ]),
      connection: value.connection,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      flavor: RunnerFlavorDtoSerializer.serialize(value.flavor),
      github_config_url: value.githubConfigUrl,
      harbor_id: value.harborId,
      max_runners: value.maxRunners,
      min_runners: value.minRunners,
      name: value.name,
      organization_id: value.organizationId,
      resources: RunnerResourcesDtoSerializer.serialize(value.resources),
      runner_group: value.runnerGroup,
      runner_image: value.runnerImage,
      runs_on: value.runsOn,
      status: GithubRunnerStatusResponseSerializer.serialize(value.status),
    };
  },
};
