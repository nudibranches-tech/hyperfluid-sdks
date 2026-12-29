// this file is @generated
use super::transit_unavailable_reason::TransitUnavailableReason;

/// Whether transfers of this bucket can use the environment's transit space,
/// and its windows. The transit bucket's name is not a
/// field: it is the platform's to pick.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchiveTransitInfo {
    pub available: bool,

    /// The source bytes one export may read.
    pub max_source_bytes: i64,

    /// The size of one transit upload.
    pub max_upload_bytes: i64,

    /// How long a completed transit export can be downloaded.
    pub retention_hours: i32,

    pub unavailable_reason: Option<TransitUnavailableReason>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchiveTransitInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        available: bool,
        max_source_bytes: i64,
        max_upload_bytes: i64,
        retention_hours: i32,
    ) -> Self {
        Self {
            available,
            max_source_bytes,
            max_upload_bytes,
            retention_hours,
            unavailable_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchiveTransitInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("max_source_bytes")?;
        let field_2 = fields.required("max_upload_bytes")?;
        let field_3 = fields.required("retention_hours")?;
        let field_4 = fields.optional("unavailable_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            max_source_bytes: field_1,
            max_upload_bytes: field_2,
            retention_hours: field_3,
            unavailable_reason: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchiveTransitInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("max_source_bytes", &self.max_source_bytes)?;
        out.put("max_upload_bytes", &self.max_upload_bytes)?;
        out.put("retention_hours", &self.retention_hours)?;
        crate::models::codec::put_some(out, "unavailable_reason", &self.unavailable_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchiveTransitInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchiveTransitInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
