// this file is @generated
import { parseDateTime } from "../datetime.js";
import { extraProperties } from "../json.js";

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
   * `true` while the pipeline is scheduling runs — the inverse of
   * [`Self::suspended`], kept as the field older clients read.
   */
  status: boolean;
  /**
   * Whether the underlying CronJob is suspended (no new scheduled runs).
   * Read from the pipeline CRD, so it reflects what the cluster will do
   * rather than what the console last asked for.
   */
  suspended: boolean;
  type: string;
}

/** Converts `PipelineResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineResponseDataSerializer = {
  parse(json: any): PipelineResponseData {
    return {
      ...extraProperties(json, [
        "created_at",
        "harbor_id",
        "id",
        "name",
        "org_id",
        "status",
        "suspended",
        "type",
      ]),
      createdAt: parseDateTime(json["created_at"]),
      harborId: json["harbor_id"],
      id: json["id"],
      name: json["name"],
      orgId: json["org_id"],
      status: json["status"],
      suspended: json["suspended"],
      type: json["type"],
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
        "status",
        "suspended",
        "type",
      ]),
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      org_id: value.orgId,
      status: value.status,
      suspended: value.suspended,
      type: value.type,
    };
  },
};
