// this file is @generated
use super::sftp_zone_view::SftpZoneView;

/// The organization's SFTP settings, one entry per storage zone.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpSettingsView {
    pub zones: Vec<SftpZoneView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpSettingsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(zones: Vec<SftpZoneView>) -> Self {
        Self {
            zones,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpSettingsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("zones")?;
        let rest = fields.rest()?;
        Ok(Self {
            zones: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpSettingsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("zones", &self.zones)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpSettingsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpSettingsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
