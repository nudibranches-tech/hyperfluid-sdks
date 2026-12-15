// this file is @generated

/// Allow one more host for the product's Builder sessions.
#[derive(Clone, Debug, PartialEq)]
pub struct AllowBuilderEgressRequest {
    /// A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`).
    pub fqdn: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AllowBuilderEgressRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdn: impl Into<String>) -> Self {
        Self {
            fqdn: fqdn.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AllowBuilderEgressRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fqdn")?;
        let rest = fields.rest()?;
        Ok(Self {
            fqdn: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AllowBuilderEgressRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fqdn", &self.fqdn)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AllowBuilderEgressRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AllowBuilderEgressRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
