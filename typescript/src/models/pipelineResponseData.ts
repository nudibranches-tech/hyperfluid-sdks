// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface PipelineResponseData {
  createdAt: Date;
  /**
   * The harbor the pipeline belongs to; the pipeline runs in that harbor's
   * namespace.
   */
  harborId: string;
  id: string;
  name: string;
  orgId: string;
  /**
   * Cron expression, `one_off` or `manual`: a manual pipeline has no
   * schedule to suspend.
   */
  schedule?: string | null | undefined;
  /**
   * `true` while the pipeline is scheduling runs — the inverse of
   * `suspended`, kept as the field older clients read.
   */
  status: boolean;
  /** Whether the underlying CronJob is suspended (no new scheduled runs). */
  suspended: boolean;
  type: string;
}

/** Converts `PipelineResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineResponseDataSerializer = {
  parse(json: any, path = "$"): PipelineResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_id",
        "id",
        "name",
        "org_id",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      orgId: decodeString(json["org_id"], path, "org_id"),
      schedule:
        json["schedule"] != null
          ? decodeString(json["schedule"], path, "schedule")
          : json["schedule"],
      status: decodeBoolean(json["status"], path, "status"),
      suspended: decodeBoolean(json["suspended"], path, "suspended"),
      type: decodeString(json["type"], path, "type"),
    };
  },

  serialize(value: PipelineResponseData): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "harborId",
        "id",
        "name",
        "orgId",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      org_id: value.orgId,
      schedule: value.schedule,
      status: value.status,
      suspended: value.suspended,
      type: value.type,
    };
  },
};
