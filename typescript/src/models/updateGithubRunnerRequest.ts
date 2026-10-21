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
  type GithubRunnerEgressModeDto,
  GithubRunnerEgressModeDtoSerializer,
} from "./githubRunnerEgressModeDto.js";
import {
  type GithubRunnerScope,
  GithubRunnerScopeSerializer,
} from "./githubRunnerScope.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
/**
 * Request body for editing a `GithubRunner` pool in place.
 *
 * **Every field is optional and absent means unchanged** — this is a partial
 * update, applied to the live CR spec as a JSON merge patch, not a replace.
 * A field that is present is validated exactly as it would be on create, and
 * the *merged* result is re-checked against every create-time rule (sizing
 * ceiling, `min <= max`, image shape, FQDN sanitation, connection exists).
 *
 * [`scope`](Self::scope) is accepted only so a scope change can be refused
 * with an explanation: the scope is what the runner scale set is registered
 * under on GitHub, and moving it means deregistering and re-registering —
 * delete and recreate the pool instead.
 */
export interface UpdateGithubRunnerRequest {
  /**
   * Move the pool to a different `GithubConnection` — the leaf name, same
   * value `CreateGithubRunnerRequest.connection` takes. Used to swap in a
   * rotated credential without deregistering the scale set. The new
   * connection must point at the same GitHub host as the current one.
   */
  connection?: string | null | undefined;
  egressMode?: GithubRunnerEgressModeDto | null | undefined;
  /**
   * Replacement egress allow-list (it replaces the previous one wholesale,
   * it is not merged entry by entry). Send `[]` to keep only the built-in
   * GitHub Actions preset. Entries are `host` (443/TCP) or `host:port`.
   */
  extraEgressFqdns?: string[] | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /** New concurrency ceiling. Live resize, same as `min_runners`. */
  maxRunners?: number | null | undefined;
  /**
   * New warm-runner floor. Live resize — ARC changes the target without
   * recreating pods.
   */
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
   *
   * Unlike every other field here this one is **not** transparent to
   * running workflows: the scale set is deregistered and registered again
   * under the new name, so a workflow still saying `runs-on: <old name>`
   * queues until it is edited.
   *
   * It is also the only edit with downtime. GitHub will not move a
   * registration's runner label in place, so the `AutoscalingRunnerSet` is
   * deleted and re-applied (under its unchanged Kubernetes name). ARC
   * drains in-flight runners first — no job is killed — but the pool
   * accepts nothing until the new registration is live. `status.message`
   * names the old value to keep using meanwhile.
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
        "egress_mode",
        "extra_egress_fqdns",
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
      egressMode:
        json["egress_mode"] != null
          ? GithubRunnerEgressModeDtoSerializer.parse(
              json["egress_mode"],
              decodePath(path, "egress_mode")
            )
          : json["egress_mode"],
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
        "egressMode",
        "extraEgressFqdns",
        "flavor",
        "maxRunners",
        "minRunners",
        "runnerGroup",
        "runnerImage",
        "runsOn",
        "scope",
      ]),
      connection: value.connection,
      egress_mode:
        value.egressMode != null
          ? GithubRunnerEgressModeDtoSerializer.serialize(value.egressMode)
          : value.egressMode,
      extra_egress_fqdns: value.extraEgressFqdns,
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
