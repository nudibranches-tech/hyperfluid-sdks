// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";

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
  parse(json: any, path = "$"): LaunchNextflowRunRequestBody {
    decodeObject(json, path);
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
      cleanup:
        json["cleanup"] != null
          ? decodeBoolean(json["cleanup"], path, "cleanup")
          : json["cleanup"],
      name:
        json["name"] != null ? decodeString(json["name"], path, "name") : json["name"],
      params:
        json["params"] != null
          ? decodeString(json["params"], path, "params")
          : json["params"],
      pipeline: decodeString(json["pipeline"], path, "pipeline"),
      profiles:
        json["profiles"] != null
          ? decodeList(
              json["profiles"],
              path,
              "profiles",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      resumeFrom:
        json["resume_from"] != null
          ? decodeString(json["resume_from"], path, "resume_from")
          : json["resume_from"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
      timeoutMinutes:
        json["timeout_minutes"] != null
          ? decodeInteger(json["timeout_minutes"], path, "timeout_minutes")
          : json["timeout_minutes"],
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
