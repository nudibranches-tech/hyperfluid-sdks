// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type LogInvestigationAction,
  LogInvestigationActionSerializer,
} from "./logInvestigationAction.js";
/** One audited step of a log investigation run. */
export interface LogInvestigationLog {
  action: LogInvestigationAction | (string & {});
  /** Runs deleted by a purge; steps or lines for the other actions. */
  count?: number | null | undefined;
  /**
   * The outcome of a `finished` run, the filters of a purge, the target of a
   * model call: a short machine key, never free text from a log.
   */
  detail?: string | null | undefined;
  organizationId: string;
  /**
   * `users.id` or OIDC subject of whoever acted, as the audit entry's
   * `oauth_id` names them; the run's owner for a run-scoped action.
   */
  ownerId?: string | null | undefined;
  /** `None` for a purge, which names no single run. */
  runId?: string | null | undefined;
  /** `container_app`, `managed_postgresql`, `organization`. */
  subjectKind?: string | null | undefined;
}

/** Converts `LogInvestigationLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogInvestigationLogSerializer = {
  parse(json: any, path = "$"): LogInvestigationLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "action",
        "count",
        "detail",
        "organization_id",
        "owner_id",
        "run_id",
        "subject_kind",
      ]),
      action: LogInvestigationActionSerializer.parse(
        json["action"],
        decodePath(path, "action")
      ),
      count:
        json["count"] != null
          ? decodeInteger(json["count"], path, "count")
          : json["count"],
      detail:
        json["detail"] != null
          ? decodeString(json["detail"], path, "detail")
          : json["detail"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      ownerId:
        json["owner_id"] != null
          ? decodeString(json["owner_id"], path, "owner_id")
          : json["owner_id"],
      runId:
        json["run_id"] != null
          ? decodeString(json["run_id"], path, "run_id")
          : json["run_id"],
      subjectKind:
        json["subject_kind"] != null
          ? decodeString(json["subject_kind"], path, "subject_kind")
          : json["subject_kind"],
    };
  },

  serialize(value: LogInvestigationLog): any {
    return {
      ...extraProperties(value, [
        "action",
        "count",
        "detail",
        "organizationId",
        "ownerId",
        "runId",
        "subjectKind",
      ]),
      action: LogInvestigationActionSerializer.serialize(value.action),
      count: value.count,
      detail: value.detail,
      organization_id: value.organizationId,
      owner_id: value.ownerId,
      run_id: value.runId,
      subject_kind: value.subjectKind,
    };
  },
};
