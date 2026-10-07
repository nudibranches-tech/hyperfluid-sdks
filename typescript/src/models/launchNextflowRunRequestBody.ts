// this file is @generated
import { extraProperties } from "../json.js";

export interface LaunchNextflowRunRequestBody {
  /** Delete intermediate work files when the run succeeds. */
  cleanup?: boolean | null | undefined;
  /**
   * The run's name (also the `NextflowRun` CR name). When omitted, one is
   * generated from the pipeline's repository slug plus a short random
   * suffix.
   */
  name?: string | null | undefined;
  /** Pipeline parameters as a JSON object, passed with `-params-file`. */
  params?: string | null | undefined;
  /**
   * A hosted-project shorthand (`nf-core/rnaseq`) or an `https://`
   * repository URL.
   */
  pipeline: string;
  /** Config profiles (`-profile`). */
  profiles?: string[] | undefined;
  /**
   * A finished run of the same environment to resume (`-resume`). Must
   * name a run in a terminal phase with a session id.
   */
  resumeFrom?: string | null | undefined;
  /** Branch, tag or commit (`-r`). Omitted runs the default branch. */
  revision?: string | null | undefined;
  /**
   * Wall-clock ceiling of the head, in minutes. Omitted resolves to the
   * platform default.
   */
  timeoutMinutes?: number | null | undefined;
}

/** Converts `LaunchNextflowRunRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const LaunchNextflowRunRequestBodySerializer = {
  parse(json: any): LaunchNextflowRunRequestBody {
    return {
      ...extraProperties(json, [
        "cleanup",
        "name",
        "params",
        "pipeline",
        "profiles",
        "resume_from",
        "revision",
        "timeout_minutes",
      ]),
      cleanup: json["cleanup"],
      name: json["name"],
      params: json["params"],
      pipeline: json["pipeline"],
      profiles: json["profiles"],
      resumeFrom: json["resume_from"],
      revision: json["revision"],
      timeoutMinutes: json["timeout_minutes"],
    };
  },

  serialize(value: LaunchNextflowRunRequestBody): any {
    return {
      ...extraProperties(value, [
        "cleanup",
        "name",
        "params",
        "pipeline",
        "profiles",
        "resumeFrom",
        "revision",
        "timeoutMinutes",
      ]),
      cleanup: value.cleanup,
      name: value.name,
      params: value.params,
      pipeline: value.pipeline,
      profiles: value.profiles,
      resume_from: value.resumeFrom,
      revision: value.revision,
      timeout_minutes: value.timeoutMinutes,
    };
  },
};
