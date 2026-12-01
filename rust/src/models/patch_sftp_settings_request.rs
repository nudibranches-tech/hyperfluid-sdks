// this file is @generated
use super::sftp_exposure::SftpExposure;

/// The organization admin's SFTP choice. The exposure is required: the
/// console never picks one on the caller's behalf.
#[derive(Clone, Debug, PartialEq)]
pub struct PatchSftpSettingsRequest {
    pub exposure: SftpExposure,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchSftpSettingsRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(exposure: impl Into<SftpExposure>) -> Self {
        Self {
            exposure: exposure.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PatchSftpSettingsRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("exposure")?;
        let rest = fields.rest()?;
        Ok(Self {
            exposure: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchSftpSettingsRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("exposure", &self.exposure)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchSftpSettingsRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchSftpSettingsRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
