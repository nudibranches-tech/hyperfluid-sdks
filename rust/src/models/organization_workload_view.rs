// this file is @generated
use super::{
    harbor_posture::HarborPosture, image_posture::ImagePosture, org_posture::OrgPosture,
    scan_pipeline_health::ScanPipelineHealth, workload_row::WorkloadRow,
};

#[derive(Clone, Debug, PartialEq)]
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

impl crate::models::codec::Decode for OrganizationWorkloadView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbors")?;
        let field_1 = fields.required("pipeline")?;
        let field_2 = fields.required("posture")?;
        let field_3 = fields.required("scanned_within_schedule_pct")?;
        let field_4 = fields.required("stale")?;
        let field_5 = fields.required("workloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbors: field_0,
            pipeline: field_1,
            posture: field_2,
            scanned_within_schedule_pct: field_3,
            stale: field_4,
            workloads: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrganizationWorkloadView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbors", &self.harbors)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("posture", &self.posture)?;
        out.put(
            "scanned_within_schedule_pct",
            &self.scanned_within_schedule_pct,
        )?;
        out.put("stale", &self.stale)?;
        out.put("workloads", &self.workloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrganizationWorkloadView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrganizationWorkloadView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
