// this file is @generated
use super::{
    scan_status::ScanStatus, scan_trigger::ScanTrigger, vulnerability_counts::VulnerabilityCounts,
};

/// A persisted image scan — one row per `(registry_id, digest)`. The `report`
/// is the full Trivy JSON; the read-views and the API surface only the summary
/// projection ([`ScanSummary`]).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ImageScan {
    pub counts: VulnerabilityCounts,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub digest: String,

    pub error: Option<String>,

    pub id: uuid::Uuid,

    pub registry_id: uuid::Uuid,

    /// Full Trivy JSON report; `None` until published / on failure.
    pub report: Option<serde_json::Value>,

    pub repository: String,

    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    pub scanner_version: Option<String>,

    /// Most severe non-empty bucket as the canonical UPPERCASE token
    /// (`CRITICAL`/`HIGH`/…); `None` when clean or not yet scanned.
    pub severity_max: Option<String>,

    pub status: ScanStatus,

    pub trigger: ScanTrigger,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ImageScan {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        created_at: chrono::DateTime<chrono::Utc>,
        digest: impl Into<String>,
        id: uuid::Uuid,
        registry_id: uuid::Uuid,
        repository: impl Into<String>,
        status: impl Into<ScanStatus>,
        trigger: impl Into<ScanTrigger>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            counts,
            created_at,
            digest: digest.into(),
            error: None,
            id,
            registry_id,
            report: None,
            repository: repository.into(),
            scanned_at: None,
            scanner_version: None,
            severity_max: None,
            status: status.into(),
            trigger: trigger.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ImageScan {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("digest")?;
        let field_3 = fields.optional("error")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.required("registry_id")?;
        let field_6 = fields.optional("report")?;
        let field_7 = fields.required("repository")?;
        let field_8 = fields.optional("scanned_at")?;
        let field_9 = fields.optional("scanner_version")?;
        let field_10 = fields.optional("severity_max")?;
        let field_11 = fields.required("status")?;
        let field_12 = fields.required("trigger")?;
        let field_13 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            created_at: field_1,
            digest: field_2,
            error: field_3,
            id: field_4,
            registry_id: field_5,
            report: field_6,
            repository: field_7,
            scanned_at: field_8,
            scanner_version: field_9,
            severity_max: field_10,
            status: field_11,
            trigger: field_12,
            updated_at: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ImageScan {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        out.put("created_at", &self.created_at)?;
        out.put("digest", &self.digest)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("id", &self.id)?;
        out.put("registry_id", &self.registry_id)?;
        crate::models::codec::put_some(out, "report", &self.report)?;
        out.put("repository", &self.repository)?;
        crate::models::codec::put_some(out, "scanned_at", &self.scanned_at)?;
        crate::models::codec::put_some(out, "scanner_version", &self.scanner_version)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        out.put("status", &self.status)?;
        out.put("trigger", &self.trigger)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ImageScan {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ImageScan {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
