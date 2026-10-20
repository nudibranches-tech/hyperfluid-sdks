// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Lifecycle status of the pool, derived from the CR `.status` subresource. */
export interface GithubRunnerStatusResponse {
  /** Total live runner pods (idle + busy). */
  currentRunners: number;
  /** Runners in a failed state. */
  failedRunners: number;
  /** Human-readable status message (last error or transition reason). */
  message?: string | null | undefined;
  /** Runners still starting up. */
  pendingRunners: number;
  /**
   * `"Pending"`, `"Provisioning"`, `"Running"`, `"Failed"`; `null` before
   * the operator acts on the CR.
   *
   * Also `"Terminating"` — not a CR phase, but derived from
   * `metadata.deletionTimestamp`: a deleted pool stays listable until the
   * operator's finalizer releases, and reporting the phase it had before the
   * delete would render it as a healthy pool.
   */
  phase?: string | null | undefined;
  /**
   * The scale-set name this pool is registered under with GitHub — the
   * exact value a workflow must put in `runs-on:`. Either the pool's
   * `runs_on` or, when that is unset, the name the operator derives (it is
   * namespace-scoped, so two harbors of one org can both run a pool called
   * `ci`). Published by the operator, so it is `null` until it has
   * reconciled the CR.
   */
  runnerScaleSetName?: string | null | undefined;
  /** Runners currently executing a job. */
  runningRunners: number;
}

/** Converts `GithubRunnerStatusResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GithubRunnerStatusResponseSerializer = {
  parse(json: any, path = "$"): GithubRunnerStatusResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current_runners",
        "failed_runners",
        "message",
        "pending_runners",
        "phase",
        "runner_scale_set_name",
        "running_runners",
      ]),
      currentRunners: decodeInteger(json["current_runners"], path, "current_runners"),
      failedRunners: decodeInteger(json["failed_runners"], path, "failed_runners"),
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      pendingRunners: decodeInteger(json["pending_runners"], path, "pending_runners"),
      phase:
        json["phase"] != null
          ? decodeString(json["phase"], path, "phase")
          : json["phase"],
      runnerScaleSetName:
        json["runner_scale_set_name"] != null
          ? decodeString(json["runner_scale_set_name"], path, "runner_scale_set_name")
          : json["runner_scale_set_name"],
      runningRunners: decodeInteger(json["running_runners"], path, "running_runners"),
    };
  },

  serialize(value: GithubRunnerStatusResponse): any {
    return {
      ...extraProperties(value, [
        "currentRunners",
        "failedRunners",
        "message",
        "pendingRunners",
        "phase",
        "runnerScaleSetName",
        "runningRunners",
      ]),
      current_runners: value.currentRunners,
      failed_runners: value.failedRunners,
      message: value.message,
      pending_runners: value.pendingRunners,
      phase: value.phase,
      runner_scale_set_name: value.runnerScaleSetName,
      running_runners: value.runningRunners,
    };
  },
};
