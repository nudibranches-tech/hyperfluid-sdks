// this file is @generated
use super::sftp_exposure_changed_log::SftpExposureChangedLog;

/// An organization admin changed where the organization's SFTP front is
/// reachable from (ADR-0067 D2): publishing it opens the object storage
/// to the internet. Recorded before any zone is written, best-effort like
/// S3 session issuance: a platform without the audit pipeline still lets
/// the change through.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditLogEventSftpExposureChangedVariant {
    pub data: SftpExposureChangedLog,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditLogEventSftpExposureChangedVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(data: SftpExposureChangedLog) -> Self {
        Self {
            data,
            r#type: "sftp_exposure_changed".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditLogEventSftpExposureChangedVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditLogEventSftpExposureChangedVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditLogEventSftpExposureChangedVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditLogEventSftpExposureChangedVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
