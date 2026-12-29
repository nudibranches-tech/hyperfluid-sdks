// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PoolUser {
    /// Names of the connections the user signs in with, besides a password.
    pub connections: Vec<String>,

    /// Milliseconds since the epoch.
    pub created_at: Option<i64>,

    pub email: Option<String>,

    pub email_verified: bool,

    pub enabled: bool,

    pub first_name: Option<String>,

    /// Whether the user has a password credential. Only set when a single
    /// user is read; absent from list results, which would need one extra
    /// call per user.
    pub has_password: Option<bool>,

    pub id: String,

    pub last_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PoolUser {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connections: Vec<String>,
        email_verified: bool,
        enabled: bool,
        id: impl Into<String>,
    ) -> Self {
        Self {
            connections,
            created_at: None,
            email: None,
            email_verified,
            enabled,
            first_name: None,
            has_password: None,
            id: id.into(),
            last_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PoolUser {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connections")?;
        let field_1 = fields.optional("created_at")?;
        let field_2 = fields.optional("email")?;
        let field_3 = fields.required("email_verified")?;
        let field_4 = fields.required("enabled")?;
        let field_5 = fields.optional("first_name")?;
        let field_6 = fields.optional("has_password")?;
        let field_7 = fields.required("id")?;
        let field_8 = fields.optional("last_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            connections: field_0,
            created_at: field_1,
            email: field_2,
            email_verified: field_3,
            enabled: field_4,
            first_name: field_5,
            has_password: field_6,
            id: field_7,
            last_name: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PoolUser {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connections", &self.connections)?;
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "email", &self.email)?;
        out.put("email_verified", &self.email_verified)?;
        out.put("enabled", &self.enabled)?;
        crate::models::codec::put_some(out, "first_name", &self.first_name)?;
        crate::models::codec::put_some(out, "has_password", &self.has_password)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_name", &self.last_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PoolUser {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PoolUser {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
