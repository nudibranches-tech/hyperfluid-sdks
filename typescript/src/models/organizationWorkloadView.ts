// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeNumber, decodeObject, decodePath } from "../decode.js";
import { type HarborPosture, HarborPostureSerializer } from "./harborPosture.js";
import { type ImagePosture, ImagePostureSerializer } from "./imagePosture.js";
import { type OrgPosture, OrgPostureSerializer } from "./orgPosture.js";
import {
  type ScanPipelineHealth,
  ScanPipelineHealthSerializer,
} from "./scanPipelineHealth.js";
import { type WorkloadRow, WorkloadRowSerializer } from "./workloadRow.js";

export interface OrganizationWorkloadView {
  /**
   * Per-harbor rollup within this view, so a console harbor page doesn't
   * need a second round trip — computed from `workloads` above, not a
   * separate query.
   */
  harbors: HarborPosture[];
  pipeline: ScanPipelineHealth;
  posture: OrgPosture;
  /**
   * Org/bucket-scoped: `%` of THIS view's own distinct digests currently
   * `Fresh` under the org's effective interval (mirrors the platform-wide
   * `WorkloadSecurityTiles::scanned_within_schedule_pct`, narrowed to this
   * view).
   */
  scannedWithinSchedulePct: number;
  /**
   * This view's own stale images (narrowed from the platform-wide
   * `WorkloadSecurityOverview.stale`), worst-first.
   */
  stale: ImagePosture[];
  workloads: WorkloadRow[];
}

/** Converts `OrganizationWorkloadView` values from (`parse`) and to (`serialize`) their JSON form. */
export const OrganizationWorkloadViewSerializer = {
  parse(json: any, path = "$"): OrganizationWorkloadView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "harbors",
        "pipeline",
        "posture",
        "scanned_within_schedule_pct",
        "stale",
        "workloads",
      ]),
      harbors: decodeList(
        json["harbors"],
        path,
        "harbors",
        (item: any, p: string, i: number) =>
          HarborPostureSerializer.parse(item, decodePath(p, i))
      ),
      pipeline: ScanPipelineHealthSerializer.parse(
        json["pipeline"],
        decodePath(path, "pipeline")
      ),
      posture: OrgPostureSerializer.parse(json["posture"], decodePath(path, "posture")),
      scannedWithinSchedulePct: decodeNumber(
        json["scanned_within_schedule_pct"],
        path,
        "scanned_within_schedule_pct"
      ),
      stale: decodeList(json["stale"], path, "stale", (item: any, p: string, i: number) =>
        ImagePostureSerializer.parse(item, decodePath(p, i))
      ),
      workloads: decodeList(
        json["workloads"],
        path,
        "workloads",
        (item: any, p: string, i: number) =>
          WorkloadRowSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: OrganizationWorkloadView): any {
    return {
      ...extraProperties(value, [
        "harbors",
        "pipeline",
        "posture",
        "scannedWithinSchedulePct",
        "stale",
        "workloads",
      ]),
      harbors: value.harbors.map((item: any) => HarborPostureSerializer.serialize(item)),
      pipeline: ScanPipelineHealthSerializer.serialize(value.pipeline),
      posture: OrgPostureSerializer.serialize(value.posture),
      scanned_within_schedule_pct: value.scannedWithinSchedulePct,
      stale: value.stale.map((item: any) => ImagePostureSerializer.serialize(item)),
      workloads: value.workloads.map((item: any) =>
        WorkloadRowSerializer.serialize(item)
      ),
    };
  },
};
