// this file is @generated
import { extraProperties } from "../json.js";
/**
 * The runner claiming a run before it starts working.
 *
 * `run_id` is present for a manual trigger (the console created the row so the
 * UI could show it immediately) and absent for a scheduled one, where the row
 * is created here — which is why a cron run appears in the history at all.
 */
export interface RegisterOptimizeRunRequest {
  jobName?: string | null | undefined;
  namespace?: string | null | undefined;
  podName?: string | null | undefined;
  runId?: string | null | undefined;
  triggerSource?: string | null | undefined;
}

/** Converts `RegisterOptimizeRunRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RegisterOptimizeRunRequestSerializer = {
  parse(json: any): RegisterOptimizeRunRequest {
    return {
      ...extraProperties(json, [
        "job_name",
        "namespace",
        "pod_name",
        "run_id",
        "trigger_source",
      ]),
      jobName: json["job_name"],
      namespace: json["namespace"],
      podName: json["pod_name"],
      runId: json["run_id"],
      triggerSource: json["trigger_source"],
    };
  },

  serialize(value: RegisterOptimizeRunRequest): any {
    return {
      ...extraProperties(value, [
        "jobName",
        "namespace",
        "podName",
        "runId",
        "triggerSource",
      ]),
      job_name: value.jobName,
      namespace: value.namespace,
      pod_name: value.podName,
      run_id: value.runId,
      trigger_source: value.triggerSource,
    };
  },
};
