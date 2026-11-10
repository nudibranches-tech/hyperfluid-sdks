// this file is @generated

/// Response for user context.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserContextResponse {
    /// Maps attribute names to the provider name that supplied them.
    pub attribute_sources: std::collections::HashMap<String, String>,

    pub attributes: serde_json::Value,

    pub user_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserContextResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attribute_sources: std::collections::HashMap<String, String>,
        attributes: serde_json::Value,
        user_id: impl Into<String>,
    ) -> Self {
        Self {
            attribute_sources,
            attributes,
            user_id: user_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserContextResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attribute_sources")?;
        let field_1 = fields.required("attributes")?;
        let field_2 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            attribute_sources: field_0,
            attributes: field_1,
            user_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserContextResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attribute_sources", &self.attribute_sources)?;
        out.put("attributes", &self.attributes)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserContextResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserContextResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
