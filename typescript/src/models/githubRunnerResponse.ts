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
  type GithubRunnerStatusResponse,
  GithubRunnerStatusResponseSerializer,
} from "./githubRunnerStatusResponse.js";
import { type RunnerFlavorDto, RunnerFlavorDtoSerializer } from "./runnerFlavorDto.js";
import {
  type RunnerResourcesDto,
  RunnerResourcesDtoSerializer,
} from "./runnerResourcesDto.js";
/**
 * Response DTO for a `GithubRunner` pool CR, including live status for
 * polling in the UI.
 */
export interface GithubRunnerResponse {
  /** Leaf name of the `GithubConnection` backing this pool. */
  connection: string;
  egressMode: GithubRunnerEgressModeDto | (string & {});
  /**
   * Destinations allowed for this pool ON TOP of the mandatory GitHub
   * Actions / registry preset every runner gets — the user-editable half of
   * the pool's egress policy.
   *
   * Returned so a client can APPEND to it. Without it the only safe edit is
   * to replace the whole list, which means the user has to retype every
   * entry to add one — and makes the "allow this blocked destination"
   * action on the pool's network tab impossible to write correctly.
   * `null` when the pool has no extras, which is how it is stored.
   */
  extraEgressFqdns?: string[] | null | undefined;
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
   * CR `metadata.name`. The `runs-on:` target is
   * `status.runner_scale_set_name`, which the operator derives from this.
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
        "egress_mode",
        "extra_egress_fqdns",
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
      egressMode: GithubRunnerEgressModeDtoSerializer.parse(
        json["egress_mode"],
        decodePath(path, "egress_mode")
      ),
      extraEgressFqdns:
        json["extra_egress_fqdns"] != null
          ? decodeList(
              json["extra_egress_fqdns"],
              path,
              "extra_egress_fqdns",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["extra_egress_fqdns"],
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
        "egressMode",
        "extraEgressFqdns",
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
      egress_mode: GithubRunnerEgressModeDtoSerializer.serialize(value.egressMode),
      extra_egress_fqdns: value.extraEgressFqdns,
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
