// this file is @generated
use super::sftp_exposure_setting::SftpExposureSetting;

/// One storage zone whose exposure the change moves.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpZoneExposureChange {
    pub previous_exposure: Option<SftpExposureSetting>,

    /// Catalog id of the storage zone (`default` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpZoneExposureChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(zone_id: impl Into<String>) -> Self {
        Self {
            previous_exposure: None,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpZoneExposureChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("previous_exposure")?;
        let field_1 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            previous_exposure: field_0,
            zone_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpZoneExposureChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "previous_exposure", &self.previous_exposure)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpZoneExposureChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpZoneExposureChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
