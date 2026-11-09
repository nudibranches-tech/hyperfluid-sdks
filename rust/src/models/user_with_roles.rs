// this file is @generated
use super::role::Role;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UserWithRoles {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub email: String,

    pub first_name: String,

    pub id: uuid::Uuid,

    pub last_name: String,

    pub roles: Vec<Role>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UserWithRoles {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        email: impl Into<String>,
        first_name: impl Into<String>,
        id: uuid::Uuid,
        last_name: impl Into<String>,
        roles: Vec<Role>,
    ) -> Self {
        Self {
            created_at,
            email: email.into(),
            first_name: first_name.into(),
            id,
            last_name: last_name.into(),
            roles,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UserWithRoles {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("email")?;
        let field_2 = fields.required("first_name")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("last_name")?;
        let field_5 = fields.required("roles")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            email: field_1,
            first_name: field_2,
            id: field_3,
            last_name: field_4,
            roles: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UserWithRoles {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("email", &self.email)?;
        out.put("first_name", &self.first_name)?;
        out.put("id", &self.id)?;
        out.put("last_name", &self.last_name)?;
        out.put("roles", &self.roles)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UserWithRoles {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UserWithRoles {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
