// this file is @generated
use super::{
    finding::Finding, fixable_counts::FixableCounts, scan_state::ScanState,
    scan_status::ScanStatus, vulnerability_counts::VulnerabilityCounts, workload_ref::WorkloadRef,
    workload_scan_trigger::WorkloadScanTrigger,
};

/// One digest's detail, as embedded in a `WorkloadDetail` or returned
/// standalone from `GET /images/{digest}`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImageScanDetail {
    pub counts: VulnerabilityCounts,

    /// Highest CVSS score among the stored findings.
    pub cvss_max: Option<f64>,

    pub digest: String,

    pub error: Option<String>,

    pub findings: Option<Vec<Finding>>,

    pub findings_truncated: bool,

    pub fixable: FixableCounts,

    pub image_ref: String,

    pub running_in: Vec<WorkloadRef>,

    pub scan_state: ScanState,

    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    /// `trivy` | `grype` — the backend of the last scan (ADR-0055 §4).
    pub scanner: Option<String>,

    pub scanner_version: Option<String>,

    pub severity_max: Option<String>,

    pub shared_from_registry_scan: Option<bool>,

    pub status: ScanStatus,

    pub trigger: WorkloadScanTrigger,

    pub vuln_db_updated_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageScanDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        digest: impl Into<String>,
        findings_truncated: bool,
        fixable: FixableCounts,
        image_ref: impl Into<String>,
        running_in: Vec<WorkloadRef>,
        scan_state: impl Into<ScanState>,
        status: impl Into<ScanStatus>,
        trigger: impl Into<WorkloadScanTrigger>,
    ) -> Self {
        Self {
            counts,
            cvss_max: None,
            digest: digest.into(),
            error: None,
            findings: None,
            findings_truncated,
            fixable,
            image_ref: image_ref.into(),
            running_in,
            scan_state: scan_state.into(),
            scanned_at: None,
            scanner: None,
            scanner_version: None,
            severity_max: None,
            shared_from_registry_scan: None,
            status: status.into(),
            trigger: trigger.into(),
            vuln_db_updated_at: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageScanDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.optional("cvss_max")?;
        let field_2 = fields.required("digest")?;
        let field_3 = fields.optional("error")?;
        let field_4 = fields.optional("findings")?;
        let field_5 = fields.required("findings_truncated")?;
        let field_6 = fields.required("fixable")?;
        let field_7 = fields.required("image_ref")?;
        let field_8 = fields.required("running_in")?;
        let field_9 = fields.required("scan_state")?;
        let field_10 = fields.optional("scanned_at")?;
        let field_11 = fields.optional("scanner")?;
        let field_12 = fields.optional("scanner_version")?;
        let field_13 = fields.optional("severity_max")?;
        let field_14 = fields.optional("shared_from_registry_scan")?;
        let field_15 = fields.required("status")?;
        let field_16 = fields.required("trigger")?;
        let field_17 = fields.optional("vuln_db_updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            cvss_max: field_1,
            digest: field_2,
            error: field_3,
            findings: field_4,
            findings_truncated: field_5,
            fixable: field_6,
            image_ref: field_7,
            running_in: field_8,
            scan_state: field_9,
            scanned_at: field_10,
            scanner: field_11,
            scanner_version: field_12,
            severity_max: field_13,
            shared_from_registry_scan: field_14,
            status: field_15,
            trigger: field_16,
            vuln_db_updated_at: field_17,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageScanDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        crate::models::codec::put_some(out, "cvss_max", &self.cvss_max)?;
        out.put("digest", &self.digest)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "findings", &self.findings)?;
        out.put("findings_truncated", &self.findings_truncated)?;
        out.put("fixable", &self.fixable)?;
        out.put("image_ref", &self.image_ref)?;
        out.put("running_in", &self.running_in)?;
        out.put("scan_state", &self.scan_state)?;
        crate::models::codec::put_some(out, "scanned_at", &self.scanned_at)?;
        crate::models::codec::put_some(out, "scanner", &self.scanner)?;
        crate::models::codec::put_some(out, "scanner_version", &self.scanner_version)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        crate::models::codec::put_some(
            out,
            "shared_from_registry_scan",
            &self.shared_from_registry_scan,
        )?;
        out.put("status", &self.status)?;
        out.put("trigger", &self.trigger)?;
        crate::models::codec::put_some(out, "vuln_db_updated_at", &self.vuln_db_updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageScanDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageScanDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
