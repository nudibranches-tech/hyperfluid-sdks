// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BucketCredentials {
    pub access_key: String,

    pub endpoint: String,

    pub secret_key: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BucketCredentials {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        access_key: impl Into<String>,
        endpoint: impl Into<String>,
        secret_key: impl Into<String>,
    ) -> Self {
        Self {
            access_key: access_key.into(),
            endpoint: endpoint.into(),
            secret_key: secret_key.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BucketCredentials {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("access_key")?;
        let field_1 = fields.required("endpoint")?;
        let field_2 = fields.required("secret_key")?;
        let rest = fields.rest()?;
        Ok(Self {
            access_key: field_0,
            endpoint: field_1,
            secret_key: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BucketCredentials {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("access_key", &self.access_key)?;
        out.put("endpoint", &self.endpoint)?;
        out.put("secret_key", &self.secret_key)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BucketCredentials {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BucketCredentials {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
