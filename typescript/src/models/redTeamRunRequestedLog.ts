// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a requested Red Team run. Never a finding, a URL or a
 * ref: the run row holds those.
 */
export interface RedTeamRunRequestedLog {
  harborId: string;
  /** `tracked` or `ad_hoc`. */
  lineage: string;
  repositoryId: string;
  runId: string;
  scmSecretId?: string | null | undefined;
  /** `manual`, `schedule`, `retest` or `api`. */
  trigger: string;
}

/** Converts `RedTeamRunRequestedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamRunRequestedLogSerializer = {
  parse(json: any, path = "$"): RedTeamRunRequestedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbor_id",
        "lineage",
        "repository_id",
        "run_id",
        "scm_secret_id",
        "trigger",
      ]),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      lineage: decodeString(json["lineage"], path, "lineage"),
      repositoryId: decodeString(json["repository_id"], path, "repository_id"),
      runId: decodeString(json["run_id"], path, "run_id"),
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
      trigger: decodeString(json["trigger"], path, "trigger"),
    };
  },

  serialize(value: RedTeamRunRequestedLog): any {
    return {
      ...extraProperties(value, [
        "harborId",
        "lineage",
        "repositoryId",
        "runId",
        "scmSecretId",
        "trigger",
      ]),
      harbor_id: value.harborId,
      lineage: value.lineage,
      repository_id: value.repositoryId,
      run_id: value.runId,
      scm_secret_id: value.scmSecretId,
      trigger: value.trigger,
    };
  },
};
