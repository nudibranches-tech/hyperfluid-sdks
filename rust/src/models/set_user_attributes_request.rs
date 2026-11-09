// this file is @generated

/// Request to set all attributes for a user (replaces existing).
#[derive(Clone, Debug, PartialEq)]
pub struct SetUserAttributesRequest {
    /// List of attributes in `namespace::value` format.
    /// Example: `["region::occitanie", "department::sales"]`
    ///
    /// Repeats are collapsed, so the limit applies to distinct attributes. The
    /// namespaces `role`, `email`, `email_domain` and `client_id` are reserved —
    /// the authorization bundles derive keys of those names from the principal's
    /// own identity and roles, so an attribute using one is refused.
    pub attributes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetUserAttributesRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(attributes: Vec<String>) -> Self {
        Self {
            attributes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SetUserAttributesRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attributes")?;
        let rest = fields.rest()?;
        Ok(Self {
            attributes: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetUserAttributesRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attributes", &self.attributes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetUserAttributesRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetUserAttributesRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
