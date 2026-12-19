// this file is @generated

/// One environment.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MemberRoleScopeEnvironmentVariant {
    pub id: uuid::Uuid,

    pub name: String,

    pub slug: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MemberRoleScopeEnvironmentVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: uuid::Uuid, name: impl Into<String>, slug: impl Into<String>) -> Self {
        Self {
            id,
            name: name.into(),
            slug: slug.into(),
            r#type: "environment".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MemberRoleScopeEnvironmentVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("id")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("slug")?;
        let field_3 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            id: field_0,
            name: field_1,
            slug: field_2,
            r#type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MemberRoleScopeEnvironmentVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        out.put("slug", &self.slug)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MemberRoleScopeEnvironmentVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MemberRoleScopeEnvironmentVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
