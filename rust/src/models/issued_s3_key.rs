// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct IssuedS3Key {
    pub access_key_id: String,

    /// A long-lived key is only valid at the gateway; presenting it to RGW
    /// answers `InvalidAccessKeyId`.
    pub endpoint: String,

    pub id: uuid::Uuid,

    pub key_epoch: i32,

    pub region: String,

    pub secret_access_key: String,

    pub tenant: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl IssuedS3Key {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key_id: impl Into<String>,
        endpoint: impl Into<String>,
        id: uuid::Uuid,
        key_epoch: i32,
        region: impl Into<String>,
        secret_access_key: impl Into<String>,
        tenant: impl Into<String>,
    ) -> Self {
        Self {
            access_key_id: access_key_id.into(),
            endpoint: endpoint.into(),
            id,
            key_epoch,
            region: region.into(),
            secret_access_key: secret_access_key.into(),
            tenant: tenant.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for IssuedS3Key {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key_id")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("key_epoch")?;
        let field_4 = fields.required("region")?;
        let field_5 = fields.required("secret_access_key")?;
        let field_6 = fields.required("tenant")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key_id: field_0,
            endpoint: field_1,
            id: field_2,
            key_epoch: field_3,
            region: field_4,
            secret_access_key: field_5,
            tenant: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for IssuedS3Key {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key_id", &self.access_key_id)?;
        out.put("endpoint", &self.endpoint)?;
        out.put("id", &self.id)?;
        out.put("key_epoch", &self.key_epoch)?;
        out.put("region", &self.region)?;
        out.put("secret_access_key", &self.secret_access_key)?;
        out.put("tenant", &self.tenant)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for IssuedS3Key {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for IssuedS3Key {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
