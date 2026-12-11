// this file is @generated
use super::{user_pool_spec::UserPoolSpec, user_pool_status::UserPoolStatus};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserPoolView {
    pub created_at: Option<String>,

    pub name: String,

    pub spec: UserPoolSpec,

    pub status: Option<UserPoolStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, spec: UserPoolSpec) -> Self {
        Self {
            created_at: None,
            name: name.into(),
            spec,
            status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("spec")?;
        let field_3 = fields.optional("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            name: field_1,
            spec: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        out.put("name", &self.name)?;
        out.put("spec", &self.spec)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
