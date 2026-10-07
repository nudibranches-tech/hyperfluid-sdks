// this file is @generated
import { extraProperties } from "../json.js";
import {
  type GithubRunnerEgressModeDto,
  GithubRunnerEgressModeDtoSerializer,
} from "./githubRunnerEgressModeDto.js";
import {
  type GithubRunnerScope,
  GithubRunnerScopeSerializer,
} from "./githubRunnerScope.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
/** Request body for creating a `GithubRunner` pool CR. */
export interface CreateGithubRunnerRequest {
  /**
   * Name of the `GithubConnection` holding the credential (as returned by
   * the connections API — the leaf name, not the full secret path).
   */
  connection: string;
  egressMode?: GithubRunnerEgressModeDto | null | undefined;
  /**
   * Extra destinations the pool's network policy allows egress to, beyond
   * the built-in GitHub Actions preset. `host` opens 443/TCP; `host:port`
   * opens that port instead (`deb.debian.org:80`,
   * `registry.corp.example:5000`).
   */
  extraEgressFqdns?: string[] | null | undefined;
  flavor?: RunnerFlavorDto | null | undefined;
  /** Ceiling on concurrent runners. Defaults to 3. */
  maxRunners?: number | null | undefined;
  /** Warm runners kept idle. Defaults to 0 (scale-to-zero). */
  minRunners?: number | null | undefined;
  /**
   * Pool name — must be a valid DNS-1123 label, at most 45 characters
   * (GitHub's runner scale-set name limit). The value workflows put in
   * `runs-on:` is the registered scale-set name the operator derives from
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
   *
   * Absent (or empty) keeps the name Hyperfluid derives, `<name>-<digest>`,
   * which is unique across the GitHub org by construction. Setting it
   * trades that for a name you choose (`ubuntu-latest`,
   * `hyperfluid-linux-l`, …); the request is rejected with a 409 if another
   * pool on the same GitHub target and runner group already claims it.
   */
  runsOn?: string | null | undefined;
  scope: GithubRunnerScope;
}

/** Converts `CreateGithubRunnerRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateGithubRunnerRequestSerializer = {
  parse(json: any): CreateGithubRunnerRequest {
    return {
      ...extraProperties(json, [
        "connection",
        "egress_mode",
        "extra_egress_fqdns",
        "flavor",
        "max_runners",
        "min_runners",
        "name",
        "runner_group",
        "runner_image",
        "runs_on",
        "scope",
      ]),
      connection: json["connection"],
      egressMode:
        json["egress_mode"] != null
          ? GithubRunnerEgressModeDtoSerializer.parse(json["egress_mode"])
          : json["egress_mode"],
      extraEgressFqdns: json["extra_egress_fqdns"],
      flavor:
        json["flavor"] != null
          ? RunnerFlavorDtoSerializer.parse(json["flavor"])
          : json["flavor"],
      maxRunners: json["max_runners"],
      minRunners: json["min_runners"],
      name: json["name"],
      runnerGroup: json["runner_group"],
      runnerImage: json["runner_image"],
      runsOn: json["runs_on"],
      scope: GithubRunnerScopeSerializer.parse(json["scope"]),
    };
  },

  serialize(value: CreateGithubRunnerRequest): any {
    return {
      ...extraProperties(value, [
        "connection",
        "egressMode",
        "extraEgressFqdns",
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
      name: value.name,
      runner_group: value.runnerGroup,
      runner_image: value.runnerImage,
      runs_on: value.runsOn,
      scope: GithubRunnerScopeSerializer.serialize(value.scope),
    };
  },
};
