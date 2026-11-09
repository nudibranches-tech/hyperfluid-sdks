// this file is @generated

/// Applies only if the principal carries attribute `key` with `value` among
/// its values. Sourced from the identity: curated claims (`email`,
/// `email_domain`, `client_id`) and the user's per-org RLS attributes
/// (`namespace::value`, grouped by namespace — e.g. `region == "occitanie"`).
#[derive(Clone, Debug, PartialEq)]
pub struct ConditionPrincipalAttributeEqualsVariant {
    pub key: String,

    pub kind: String,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConditionPrincipalAttributeEqualsVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, value: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            kind: "principal_attribute_equals".into(),
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConditionPrincipalAttributeEqualsVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("kind")?;
        let field_2 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            kind: field_1,
            value: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConditionPrincipalAttributeEqualsVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("kind", &self.kind)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConditionPrincipalAttributeEqualsVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConditionPrincipalAttributeEqualsVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
