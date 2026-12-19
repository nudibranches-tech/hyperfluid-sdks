// this file is @generated

/// A scope path that names no environment of the organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MemberRoleScopeOtherVariant {
    pub scope_path: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MemberRoleScopeOtherVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(scope_path: impl Into<String>) -> Self {
        Self {
            scope_path: scope_path.into(),
            r#type: "other".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MemberRoleScopeOtherVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("scope_path")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            scope_path: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MemberRoleScopeOtherVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("scope_path", &self.scope_path)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MemberRoleScopeOtherVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MemberRoleScopeOtherVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
