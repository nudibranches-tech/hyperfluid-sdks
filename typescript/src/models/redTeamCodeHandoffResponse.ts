// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * The preview of a finding's hand-off to a new Code session: what the member
 * reads before starting it with `POST …/code/sessions` and
 * `handoff: {run_id, finding_id}`, which resolves the same fields server
 * side into a `security_review` session. Its prompt reaches the agent only if
 * the agent asks before every write-class tool call.
 */
export interface RedTeamCodeHandoffResponse {
  findingId: string;
  /** Markdown, the audit's strings fenced as in the workstation hand-off. */
  prompt: string;
  /** `github`, `gitlab` or `forgejo`. */
  repositoryProvider: string;
  repositoryUrl: string;
  runId: string;
  /** The repository's organization credential, when it has one. */
  scmSecretId?: string | null | undefined;
}

/** Converts `RedTeamCodeHandoffResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamCodeHandoffResponseSerializer = {
  parse(json: any, path = "$"): RedTeamCodeHandoffResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "finding_id",
        "prompt",
        "repository_provider",
        "repository_url",
        "run_id",
        "scm_secret_id",
      ]),
      findingId: decodeString(json["finding_id"], path, "finding_id"),
      prompt: decodeString(json["prompt"], path, "prompt"),
      repositoryProvider: decodeString(
        json["repository_provider"],
        path,
        "repository_provider"
      ),
      repositoryUrl: decodeString(json["repository_url"], path, "repository_url"),
      runId: decodeString(json["run_id"], path, "run_id"),
      scmSecretId:
        json["scm_secret_id"] != null
          ? decodeString(json["scm_secret_id"], path, "scm_secret_id")
          : json["scm_secret_id"],
    };
  },

  serialize(value: RedTeamCodeHandoffResponse): any {
    return {
      ...extraProperties(value, [
        "findingId",
        "prompt",
        "repositoryProvider",
        "repositoryUrl",
        "runId",
        "scmSecretId",
      ]),
      finding_id: value.findingId,
      prompt: value.prompt,
      repository_provider: value.repositoryProvider,
      repository_url: value.repositoryUrl,
      run_id: value.runId,
      scm_secret_id: value.scmSecretId,
    };
  },
};
