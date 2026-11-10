// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateUser {
    pub email: String,

    pub first_name: String,

    pub last_name: String,

    pub oauth_id: uuid::Uuid,

    pub organization_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateUser {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        first_name: impl Into<String>,
        last_name: impl Into<String>,
        oauth_id: uuid::Uuid,
    ) -> Self {
        Self {
            email: email.into(),
            first_name: first_name.into(),
            last_name: last_name.into(),
            oauth_id,
            organization_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `organization_id`.
    #[must_use]
    pub fn organization_id(mut self, organization_id: impl Into<uuid::Uuid>) -> Self {
        self.organization_id = Some(Some(organization_id.into()));
        self
    }

    /// Sends `organization_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_organization_id(mut self) -> Self {
        self.organization_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateUser {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("email")?;
        let field_1 = fields.required("first_name")?;
        let field_2 = fields.required("last_name")?;
        let field_3 = fields.required("oauth_id")?;
        let field_4 = fields.nullable("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            email: field_0,
            first_name: field_1,
            last_name: field_2,
            oauth_id: field_3,
            organization_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateUser {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("email", &self.email)?;
        out.put("first_name", &self.first_name)?;
        out.put("last_name", &self.last_name)?;
        out.put("oauth_id", &self.oauth_id)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateUser {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateUser {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
