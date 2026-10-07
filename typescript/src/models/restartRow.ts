// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";
import { type WorkloadKind, WorkloadKindSerializer } from "./workloadKind.js";

export interface RestartRow {
  container: string;
  exitCode?: number | null | undefined;
  finishedAt?: Date | null | undefined;
  kind: WorkloadKind;
  lastTerminationReason?: string | null | undefined;
  name: string;
  namespace: string;
  pod: string;
  restartCount: number;
  restarts1h?: number | null | undefined;
  restarts24h?: number | null | undefined;
  waitingReason?: string | null | undefined;
}

/** Converts `RestartRow` values from (`parse`) and to (`serialize`) their JSON form. */
export const RestartRowSerializer = {
  parse(json: any): RestartRow {
    return {
      ...extraProperties(json, [
        "container",
        "exit_code",
        "finished_at",
        "kind",
        "last_termination_reason",
        "name",
        "namespace",
        "pod",
        "restart_count",
        "restarts_1h",
        "restarts_24h",
        "waiting_reason",
      ]),
      container: json["container"],
      exitCode: json["exit_code"],
      finishedAt:
        json["finished_at"] != null
          ? parseDateTime(json["finished_at"])
          : json["finished_at"],
      kind: WorkloadKindSerializer.parse(json["kind"]),
      lastTerminationReason: json["last_termination_reason"],
      name: json["name"],
      namespace: json["namespace"],
      pod: json["pod"],
      restartCount: json["restart_count"],
      restarts1h: json["restarts_1h"],
      restarts24h: json["restarts_24h"],
      waitingReason: json["waiting_reason"],
    };
  },

  serialize(value: RestartRow): any {
    return {
      ...extraProperties(value, [
        "container",
        "exitCode",
        "finishedAt",
        "kind",
        "lastTerminationReason",
        "name",
        "namespace",
        "pod",
        "restartCount",
        "restarts1h",
        "restarts24h",
        "waitingReason",
      ]),
      container: value.container,
      exit_code: value.exitCode,
      finished_at: value.finishedAt,
      kind: WorkloadKindSerializer.serialize(value.kind),
      last_termination_reason: value.lastTerminationReason,
      name: value.name,
      namespace: value.namespace,
      pod: value.pod,
      restart_count: value.restartCount,
      restarts_1h: value.restarts1h,
      restarts_24h: value.restarts24h,
      waiting_reason: value.waitingReason,
    };
  },
};
