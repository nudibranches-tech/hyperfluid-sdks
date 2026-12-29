// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubRunnerScope,
  GithubRunnerScopeSerializer,
} from "./githubRunnerScope.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Request body for creating a pool of GitHub runners. */
export interface CreateGithubRunnerRequest {
  /**
   * Name of the `GithubConnection` holding the credential (as returned by
   * the connections API — the leaf name, not the full secret path).
   */
  connection: string;
  egress?: WorkloadEgress | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /** Ceiling on concurrent runners. Defaults to 3. */
  maxRunners?: number | null | undefined;
  /** Warm runners kept idle. Defaults to 0 (scale-to-zero). */
  minRunners?: number | null | undefined;
  /**
   * Pool name — must be a valid DNS-1123 label, at most 45 characters
   * (GitHub's runner scale-set name limit). The value workflows put in
   * `runs-on:` is the registered scale-set name the platform derives from
   * it and reports back as `status.runner_scale_set_name`.
   */
  name: string;
  /** GitHub runner group (org scope only). Defaults to GitHub's default group. */
  runnerGroup?: string | null | undefined;
  /**
   * Runner container image override. Defaults to the platform-pinned
   * `ghcr.io/actions/actions-runner` release.
   */
  runnerImage?: string | null | undefined;
  /**
   * The name this pool registers under with GitHub — **the value workflows
   * put in `runs-on:`**, and the only thing GitHub schedules a job on for a
   * runner scale set.
   */
  runsOn?: string | null | undefined;
  scope: GithubRunnerScope;
}

/** Converts `CreateGithubRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGithubRunnerRequestSerializer = {
  parse(json: any, path = "$"): CreateGithubRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connection",
        "egress",
        "flavor",
        "max_runners",
        "min_runners",
        "name",
        "runner_group",
        "runner_image",
        "runs_on",
        "scope",
      ]),
      connection: decodeString(json["connection"], path, "connection"),
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      flavor:
        json["flavor"] != null
          ? RunnerFlavorDtoSerializer.parse(json["flavor"], decodePath(path, "flavor"))
          : json["flavor"],
      maxRunners:
        json["max_runners"] != null
          ? decodeInteger(json["max_runners"], path, "max_runners")
          : json["max_runners"],
      minRunners:
        json["min_runners"] != null
          ? decodeInteger(json["min_runners"], path, "min_runners")
          : json["min_runners"],
      name: decodeString(json["name"], path, "name"),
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
      scope: GithubRunnerScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
    };
  },

  serialize(value: CreateGithubRunnerRequest): any {
    return {
      ...extraProperties(value, [
        "connection",
        "egress",
        "flavor",
        "maxRunners",
        "minRunners",
        "name",
        "runnerGroup",
        "runnerImage",
        "runsOn",
        "scope",
      ]),
      connection: value.connection,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      flavor:
        value.flavor != null
          ? RunnerFlavorDtoSerializer.serialize(value.flavor)
          : value.flavor,
      max_runners: value.maxRunners,
      min_runners: value.minRunners,
      name: value.name,
      runner_group: value.runnerGroup,
      runner_image: value.runnerImage,
      runs_on: value.runsOn,
      scope: GithubRunnerScopeSerializer.serialize(value.scope),
    };
  },
};
