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
  parse(json: any, path = "$"): PipelineResponseData {
    decodeObject(json, path);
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
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      orgId: decodeString(json["org_id"], path, "org_id"),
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
