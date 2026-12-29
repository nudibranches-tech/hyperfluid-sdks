// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type OffPeakMode, OffPeakModeSerializer } from "./offPeakMode.js";
import {
  type PipelineDetailGroup,
  PipelineDetailGroupSerializer,
} from "./pipelineDetailGroup.js";
import { type WorkloadEgress, WorkloadEgressSerializer } from "./workloadEgress.js";
import {
  type WorkloadEgressStatus,
  WorkloadEgressStatusSerializer,
} from "./workloadEgressStatus.js";

export interface PipelineDetailResponse {
  createdAt: Date;
  /**
   * The destination prefix applied to all files written to the destination bucket.
   * Used to construct the correct S3 browser path from a source-relative ref key.
   */
  destinationPrefix?: string | null | undefined;
  egress?: WorkloadEgress | null | undefined;
  egressStatus?: WorkloadEgressStatus | null | undefined;
  groups: PipelineDetailGroup[];
  /**
   * The harbor the pipeline belongs to; the pipeline runs in that harbor's
   * namespace.
   */
  harborId: string;
  id: string;
  name: string;
  offPeak?: (OffPeakMode | (string & {})) | null | undefined;
  /** Cron expression for scheduled pipelines, or "one_off" for one-time runs. */
  schedule: string;
  status: boolean;
  suspended: boolean;
  type: string;
}

/** Converts `PipelineDetailResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PipelineDetailResponseSerializer = {
  parse(json: any, path = "$"): PipelineDetailResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "destination_prefix",
        "egress",
        "egress_status",
        "groups",
        "harbor_id",
        "id",
        "name",
        "off_peak",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      destinationPrefix:
        json["destination_prefix"] != null
          ? decodeString(json["destination_prefix"], path, "destination_prefix")
          : json["destination_prefix"],
      egress:
        json["egress"] != null
          ? WorkloadEgressSerializer.parse(json["egress"], decodePath(path, "egress"))
          : json["egress"],
      egressStatus:
        json["egress_status"] != null
          ? WorkloadEgressStatusSerializer.parse(
              json["egress_status"],
              decodePath(path, "egress_status")
            )
          : json["egress_status"],
      groups: decodeList(
        json["groups"],
        path,
        "groups",
        (item: any, p: string, i: number) =>
          PipelineDetailGroupSerializer.parse(item, decodePath(p, i))
      ),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      offPeak:
        json["off_peak"] != null
          ? OffPeakModeSerializer.parse(json["off_peak"], decodePath(path, "off_peak"))
          : json["off_peak"],
      schedule: decodeString(json["schedule"], path, "schedule"),
      status: decodeBoolean(json["status"], path, "status"),
      suspended: decodeBoolean(json["suspended"], path, "suspended"),
      type: decodeString(json["type"], path, "type"),
    };
  },

  serialize(value: PipelineDetailResponse): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "destinationPrefix",
        "egress",
        "egressStatus",
        "groups",
        "harborId",
        "id",
        "name",
        "offPeak",
        "schedule",
        "status",
        "suspended",
        "type",
      ]),
      created_at: value.createdAt,
      destination_prefix: value.destinationPrefix,
      egress:
        value.egress != null
          ? WorkloadEgressSerializer.serialize(value.egress)
          : value.egress,
      egress_status:
        value.egressStatus != null
          ? WorkloadEgressStatusSerializer.serialize(value.egressStatus)
          : value.egressStatus,
      groups: value.groups.map((item: any) =>
        PipelineDetailGroupSerializer.serialize(item)
      ),
      harbor_id: value.harborId,
      id: value.id,
      name: value.name,
      off_peak:
        value.offPeak != null
          ? OffPeakModeSerializer.serialize(value.offPeak)
          : value.offPeak,
      schedule: value.schedule,
      status: value.status,
      suspended: value.suspended,
      type: value.type,
    };
  },
};
