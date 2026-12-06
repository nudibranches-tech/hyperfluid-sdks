// this file is @generated
use super::sftp_zone_view::SftpZoneView;

/// The organization's SFTP settings, one entry per storage zone.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpSettingsView {
    /// Whether this platform has a public Gateway for SFTP (ADR-0067 D9).
    /// While false, endpoints are reachable from inside the platform only and
    /// a move to `tcp_route` is refused; a zone already on `tcp_route` keeps
    /// it, unpublished. It says the Gateway is configured, not that it works:
    /// the zone's `SftpExposed` condition says that.
    pub public_exposure_available: bool,

    pub zones: Vec<SftpZoneView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpSettingsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(public_exposure_available: bool, zones: Vec<SftpZoneView>) -> Self {
        Self {
            public_exposure_available,
            zones,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpSettingsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("public_exposure_available")?;
        let field_1 = fields.required("zones")?;
        let rest = fields.rest()?;
        Ok(Self {
            public_exposure_available: field_0,
            zones: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpSettingsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("public_exposure_available", &self.public_exposure_available)?;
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
