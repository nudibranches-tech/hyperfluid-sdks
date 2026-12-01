// this file is @generated
use super::sftp_client_address::SftpClientAddress;

/// A bucket of the environment, as a home for an SFTP account: whether the
/// SFTP front of its storage zone can check a source restriction. What the
/// account form needs, readable by whoever may list the environment's SFTP
/// accounts without the organization's storage settings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpBucketView {
    /// The bucket's name in the environment (its `HFBucket` name).
    pub bucket: String,

    pub client_address: Option<SftpClientAddress>,

    /// Whether an account homed in this bucket may carry a source restriction:
    /// the create and patch routes accept one exactly when this is `true`.
    pub source_restrictions_enforceable: bool,

    /// Catalog id of the bucket's storage zone.
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpBucketView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bucket: impl Into<String>,
        source_restrictions_enforceable: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            bucket: bucket.into(),
            client_address: None,
            source_restrictions_enforceable,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpBucketView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bucket")?;
        let field_1 = fields.optional("client_address")?;
        let field_2 = fields.required("source_restrictions_enforceable")?;
        let field_3 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            bucket: field_0,
            client_address: field_1,
            source_restrictions_enforceable: field_2,
            zone_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpBucketView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bucket", &self.bucket)?;
        crate::models::codec::put_some(out, "client_address", &self.client_address)?;
        out.put(
            "source_restrictions_enforceable",
            &self.source_restrictions_enforceable,
        )?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpBucketView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpBucketView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
