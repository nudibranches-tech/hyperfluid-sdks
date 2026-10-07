// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): OrganizationWorkloadView {
    return {
      ...extraProperties(json, [
        "harbors",
        "pipeline",
        "posture",
        "scanned_within_schedule_pct",
        "stale",
        "workloads",
      ]),
      harbors: json["harbors"].map((item: any) => HarborPostureSerializer.parse(item)),
      pipeline: ScanPipelineHealthSerializer.parse(json["pipeline"]),
      posture: OrgPostureSerializer.parse(json["posture"]),
      scannedWithinSchedulePct: json["scanned_within_schedule_pct"],
      stale: json["stale"].map((item: any) => ImagePostureSerializer.parse(item)),
      workloads: json["workloads"].map((item: any) => WorkloadRowSerializer.parse(item)),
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
