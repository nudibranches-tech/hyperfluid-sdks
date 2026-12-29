// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type GithubRunnerScope,
  GithubRunnerScopeSerializer,
} from "./githubRunnerScope.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** Request body for editing a `GithubRunner` pool in place. */
export interface UpdateGithubRunnerRequest {
  /**
   * Move the pool to a different `GithubConnection` — the leaf name, same
   * value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
   * rotated credential without deregistering the scale set. The new
   * connection must point at the same GitHub host as the current one.
   */
  connection?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /** New concurrency ceiling. Live resize, same as `min_runners`. */
  maxRunners?: number | null | undefined;
  /** New warm-runner floor. Applied without recreating pods. */
  minRunners?: number | null | undefined;
  /**
   * New GitHub runner group (org scope only). Send `""` to fall back to
   * GitHub's default group.
   */
  runnerGroup?: string | null | undefined;
  /**
   * New runner container image. Rolls the runner template, same as
   * `flavor`. Send `""` to go back to the platform-pinned default.
   */
  runnerImage?: string | null | undefined;
  /**
   * New `runs-on:` name. Send `""` to go back to the name Hyperfluid
   * derives from the pool name.
   */
  runsOn?: string | null | undefined;
  scope?: GithubRunnerScope | null | undefined;
}

/** Converts `UpdateGithubRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const UpdateGithubRunnerRequestSerializer = {
  parse(json: any, path = "$"): UpdateGithubRunnerRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "connection",
        "egress",
        "flavor",
        "max_runners",
        "min_runners",
        "runner_group",
        "runner_image",
        "runs_on",
        "scope",
      ]),
      connection:
        json["connection"] != null
          ? decodeString(json["connection"], path, "connection")
          : json["connection"],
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
      scope:
        json["scope"] != null
          ? GithubRunnerScopeSerializer.parse(json["scope"], decodePath(path, "scope"))
          : json["scope"],
    };
  },

  serialize(value: UpdateGithubRunnerRequest): any {
    return {
      ...extraProperties(value, [
        "connection",
        "egress",
        "flavor",
        "maxRunners",
        "minRunners",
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
      runner_group: value.runnerGroup,
      runner_image: value.runnerImage,
      runs_on: value.runsOn,
      scope:
        value.scope != null
          ? GithubRunnerScopeSerializer.serialize(value.scope)
          : value.scope,
    };
  },
};
