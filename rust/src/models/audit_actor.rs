// this file is @generated

/// The person behind a decision, when its `oauth_id` resolved to a console user.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AuditActor {
    pub email: String,

    pub first_name: String,

    pub id: uuid::Uuid,

    pub last_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuditActor {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        first_name: impl Into<String>,
        id: uuid::Uuid,
        last_name: impl Into<String>,
    ) -> Self {
        Self {
            email: email.into(),
            first_name: first_name.into(),
            id,
            last_name: last_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuditActor {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("email")?;
        let field_1 = fields.required("first_name")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("last_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            email: field_0,
            first_name: field_1,
            id: field_2,
            last_name: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuditActor {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("email", &self.email)?;
        out.put("first_name", &self.first_name)?;
        out.put("id", &self.id)?;
        out.put("last_name", &self.last_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuditActor {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuditActor {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
