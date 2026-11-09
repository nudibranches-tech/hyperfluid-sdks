// this file is @generated
use super::{
    fixable_counts::FixableCounts, org_ref::OrgRef, scan_state::ScanState,
    vulnerability_counts::VulnerabilityCounts,
};

/// One digest's cross-workload posture, the `top_images`/`stale` row shape.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImagePosture {
    pub counts: VulnerabilityCounts,

    pub digest: String,

    pub fixable: FixableCounts,

    pub image_ref: String,

    pub organizations: Vec<OrgRef>,

    pub scan_state: ScanState,

    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    pub severity_max: Option<String>,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImagePosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        digest: impl Into<String>,
        fixable: FixableCounts,
        image_ref: impl Into<String>,
        organizations: Vec<OrgRef>,
        scan_state: impl Into<ScanState>,
        workloads: i64,
    ) -> Self {
        Self {
            counts,
            digest: digest.into(),
            fixable,
            image_ref: image_ref.into(),
            organizations,
            scan_state: scan_state.into(),
            scanned_at: None,
            severity_max: None,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImagePosture {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.required("digest")?;
        let field_2 = fields.required("fixable")?;
        let field_3 = fields.required("image_ref")?;
        let field_4 = fields.required("organizations")?;
        let field_5 = fields.required("scan_state")?;
        let field_6 = fields.optional("scanned_at")?;
        let field_7 = fields.optional("severity_max")?;
        let field_8 = fields.required("workloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            digest: field_1,
            fixable: field_2,
            image_ref: field_3,
            organizations: field_4,
            scan_state: field_5,
            scanned_at: field_6,
            severity_max: field_7,
            workloads: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImagePosture {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        out.put("digest", &self.digest)?;
        out.put("fixable", &self.fixable)?;
        out.put("image_ref", &self.image_ref)?;
        out.put("organizations", &self.organizations)?;
        out.put("scan_state", &self.scan_state)?;
        crate::models::codec::put_some(out, "scanned_at", &self.scanned_at)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        out.put("workloads", &self.workloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImagePosture {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImagePosture {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
