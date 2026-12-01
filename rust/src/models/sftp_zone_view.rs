// this file is @generated
use super::{
    sftp_client_address::SftpClientAddress, sftp_condition_view::SftpConditionView,
    sftp_exposure::SftpExposure,
};

/// A storage zone's SFTP front.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpZoneView {
    pub client_address: Option<SftpClientAddress>,

    /// `SftpReady` and `SftpExposed`, when the operator has set them.
    pub conditions: Vec<SftpConditionView>,

    /// Whether SFTP is on for this zone. Follows the organization's feature;
    /// `false` until the console's feature sync has reached the zone.
    pub enabled: bool,

    /// Public `sftp://host:port`, once the front is published.
    pub endpoint: Option<String>,

    pub exposure: Option<SftpExposure>,

    /// `SHA256:…` host-key fingerprints, for partners to pin.
    pub host_key_fingerprints: Vec<String>,

    /// In-cluster `host:port`, while SFTP is on.
    pub internal_endpoint: Option<String>,

    /// The port allocated on the SFTP gateway, while the exposure exists.
    pub public_port: Option<i32>,

    /// Whether an account of this zone may carry a source restriction: only
    /// when the published mode is `preserved` or `proxy_protocol`.
    pub source_restrictions_enforceable: bool,

    /// Catalog id of the storage zone (`default` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpZoneView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conditions: Vec<SftpConditionView>,
        enabled: bool,
        host_key_fingerprints: Vec<String>,
        source_restrictions_enforceable: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            client_address: None,
            conditions,
            enabled,
            endpoint: None,
            exposure: None,
            host_key_fingerprints,
            internal_endpoint: None,
            public_port: None,
            source_restrictions_enforceable,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpZoneView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("client_address")?;
        let field_1 = fields.required("conditions")?;
        let field_2 = fields.required("enabled")?;
        let field_3 = fields.optional("endpoint")?;
        let field_4 = fields.optional("exposure")?;
        let field_5 = fields.required("host_key_fingerprints")?;
        let field_6 = fields.optional("internal_endpoint")?;
        let field_7 = fields.optional("public_port")?;
        let field_8 = fields.required("source_restrictions_enforceable")?;
        let field_9 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_address: field_0,
            conditions: field_1,
            enabled: field_2,
            endpoint: field_3,
            exposure: field_4,
            host_key_fingerprints: field_5,
            internal_endpoint: field_6,
            public_port: field_7,
            source_restrictions_enforceable: field_8,
            zone_id: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpZoneView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_address", &self.client_address)?;
        out.put("conditions", &self.conditions)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "endpoint", &self.endpoint)?;
        crate::models::codec::put_some(out, "exposure", &self.exposure)?;
        out.put("host_key_fingerprints", &self.host_key_fingerprints)?;
        crate::models::codec::put_some(out, "internal_endpoint", &self.internal_endpoint)?;
        crate::models::codec::put_some(out, "public_port", &self.public_port)?;
        out.put(
            "source_restrictions_enforceable",
            &self.source_restrictions_enforceable,
        )?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpZoneView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpZoneView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
