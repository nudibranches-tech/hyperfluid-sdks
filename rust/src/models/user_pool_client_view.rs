// this file is @generated
use super::{
    user_pool_client_spec::UserPoolClientSpec, user_pool_client_status::UserPoolClientStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserPoolClientView {
    pub name: String,

    /// The container app this client was created for, if any.
    pub owner_app: Option<String>,

    pub spec: UserPoolClientSpec,

    pub status: Option<UserPoolClientStatus>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserPoolClientView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, spec: UserPoolClientSpec) -> Self {
        Self {
            name: name.into(),
            owner_app: None,
            spec,
            status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserPoolClientView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("name")?;
        let field_1 = fields.optional("owner_app")?;
        let field_2 = fields.required("spec")?;
        let field_3 = fields.optional("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            name: field_0,
            owner_app: field_1,
            spec: field_2,
            status: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserPoolClientView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "owner_app", &self.owner_app)?;
        out.put("spec", &self.spec)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserPoolClientView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserPoolClientView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
