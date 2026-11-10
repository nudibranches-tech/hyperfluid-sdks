// this file is @generated
use super::{scan_status::ScanStatus, vulnerability_counts::VulnerabilityCounts};

/// Lightweight projection for read-views (catalog/tag badges) and list endpoints
/// — never carries the full `report` blob.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScanSummary {
    pub counts: VulnerabilityCounts,

    pub digest: String,

    pub scanned_at: Option<chrono::DateTime<chrono::Utc>>,

    pub severity_max: Option<String>,

    pub status: ScanStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScanSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        counts: VulnerabilityCounts,
        digest: impl Into<String>,
        status: impl Into<ScanStatus>,
    ) -> Self {
        Self {
            counts,
            digest: digest.into(),
            scanned_at: None,
            severity_max: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScanSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("counts")?;
        let field_1 = fields.required("digest")?;
        let field_2 = fields.optional("scanned_at")?;
        let field_3 = fields.optional("severity_max")?;
        let field_4 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            counts: field_0,
            digest: field_1,
            scanned_at: field_2,
            severity_max: field_3,
            status: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScanSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("counts", &self.counts)?;
        out.put("digest", &self.digest)?;
        crate::models::codec::put_some(out, "scanned_at", &self.scanned_at)?;
        crate::models::codec::put_some(out, "severity_max", &self.severity_max)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScanSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScanSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
