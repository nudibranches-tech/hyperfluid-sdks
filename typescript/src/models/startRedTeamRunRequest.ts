// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type RedTeamProfile, RedTeamProfileSerializer } from "./redTeamProfile.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
/** `POST /runs`. `budget` and `model` take the platform default when absent. */
export interface StartRedTeamRunRequest {
  /** Agent invocations. Absent: the profile's default. */
  budget?: number | null | undefined;
  diffBase?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  /**
   * The model the audit runs on. Absent: the environment's audit model,
   * else the platform default. A model the `red_team_allowed_models` rule
   * does not list is reached only while it is served in the cluster.
   */
  model?: string | null | undefined;
  profile: RedTeamProfile;
  /**
   * A branch, tag or commit other than the tracked ref; needs the
   * `red_team_branch_runs` rule. Absent: the tracked ref.
   */
  ref?: string | null | undefined;
  repositoryId: string;
  scopePaths?: string[] | null | undefined;
}

/** Converts `StartRedTeamRunRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const StartRedTeamRunRequestSerializer = {
  parse(json: any, path = "$"): StartRedTeamRunRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "budget",
        "diff_base",
        "egress",
        "model",
        "profile",
        "ref",
        "repository_id",
        "scope_paths",
      ]),
      budget:
        json["budget"] != null
          ? decodeInteger(json["budget"], path, "budget")
          : json["budget"],
      diffBase:
        json["diff_base"] != null
          ? decodeString(json["diff_base"], path, "diff_base")
          : json["diff_base"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      model:
        json["model"] != null
          ? decodeString(json["model"], path, "model")
          : json["model"],
      profile: RedTeamProfileSerializer.parse(
        json["profile"],
        decodePath(path, "profile")
      ),
      ref: json["ref"] != null ? decodeString(json["ref"], path, "ref") : json["ref"],
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      scopePaths:
        json["scope_paths"] != null
          ? decodeList(
              json["scope_paths"],
              path,
              "scope_paths",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["scope_paths"],
    };
  },

  serialize(value: StartRedTeamRunRequest): any {
    return {
      ...extraProperties(value, [
        "budget",
        "diffBase",
        "egress",
        "model",
        "profile",
        "ref",
        "repositoryId",
        "scopePaths",
      ]),
      budget: value.budget,
      diff_base: value.diffBase,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      model: value.model,
      profile: RedTeamProfileSerializer.serialize(value.profile),
      ref: value.ref,
      repository_id: value.repositoryId,
      scope_paths: value.scopePaths,
    };
  },
};
