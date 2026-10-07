// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    harbor_posture::HarborPosture, image_posture::ImagePosture, org_posture::OrgPosture,
    scan_pipeline_health::ScanPipelineHealth, workload_row::WorkloadRow,
};

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct OrganizationWorkloadView {
    /// Per-harbor rollup within this view, so a console harbor page doesn't
    /// need a second round trip — computed from `workloads` above, not a
    /// separate query.
    pub harbors: Vec<HarborPosture>,

    pub pipeline: ScanPipelineHealth,

    pub posture: OrgPosture,

    /// Org/bucket-scoped: `%` of THIS view's own distinct digests currently
    /// `Fresh` under the org's effective interval (mirrors the platform-wide
    /// `WorkloadSecurityTiles::scanned_within_schedule_pct`, narrowed to this
    /// view).
    pub scanned_within_schedule_pct: f64,

    /// This view's own stale images (narrowed from the platform-wide
    /// `WorkloadSecurityOverview.stale`), worst-first.
    pub stale: Vec<ImagePosture>,

    pub workloads: Vec<WorkloadRow>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrganizationWorkloadView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbors: Vec<HarborPosture>,
        pipeline: ScanPipelineHealth,
        posture: OrgPosture,
        scanned_within_schedule_pct: f64,
        stale: Vec<ImagePosture>,
        workloads: Vec<WorkloadRow>,
    ) -> Self {
        Self {
            harbors,
            pipeline,
            posture,
            scanned_within_schedule_pct,
            stale,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}
