// this file is @generated

/// The whole organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MemberRoleScopeOrganizationVariant {
    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MemberRoleScopeOrganizationVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            r#type: "organization".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MemberRoleScopeOrganizationVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#type: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MemberRoleScopeOrganizationVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MemberRoleScopeOrganizationVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MemberRoleScopeOrganizationVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `type` to `organization`.
impl Default for MemberRoleScopeOrganizationVariant {
    fn default() -> Self {
        Self {
            r#type: "organization".into(),
            extra: serde_json::Map::new(),
        }
    }
}
