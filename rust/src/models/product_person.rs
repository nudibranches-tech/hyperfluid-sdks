// this file is @generated
use super::person_role::PersonRole;

/// A person of a product with every role they hold on it.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProductPerson {
    /// As the group lists it.
    pub email: Option<String>,

    pub roles: Vec<PersonRole>,

    pub user_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProductPerson {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(roles: Vec<PersonRole>, user_id: uuid::Uuid) -> Self {
        Self {
            email: None,
            roles,
            user_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProductPerson {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("email")?;
        let field_1 = fields.required("roles")?;
        let field_2 = fields.required("user_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            email: field_0,
            roles: field_1,
            user_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProductPerson {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "email", &self.email)?;
        out.put("roles", &self.roles)?;
        out.put("user_id", &self.user_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProductPerson {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProductPerson {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
