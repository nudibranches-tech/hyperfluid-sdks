// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateApiKeyResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    /// The data tags bound to the key (ADR-0098).
    pub data_tags: Option<Vec<String>>,

    pub expires_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    pub key: String,

    pub key_prefix: String,

    pub name: String,

    pub scopes: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateApiKeyResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        key: impl Into<String>,
        key_prefix: impl Into<String>,
        name: impl Into<String>,
        scopes: Vec<String>,
    ) -> Self {
        Self {
            created_at,
            data_tags: None,
            expires_at: None,
            id,
            key: key.into(),
            key_prefix: key_prefix.into(),
            name: name.into(),
            scopes,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateApiKeyResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.optional("data_tags")?;
        let field_2 = fields.optional("expires_at")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("key")?;
        let field_5 = fields.required("key_prefix")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("scopes")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            data_tags: field_1,
            expires_at: field_2,
            id: field_3,
            key: field_4,
            key_prefix: field_5,
            name: field_6,
            scopes: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateApiKeyResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "data_tags", &self.data_tags)?;
        crate::models::codec::put_some(out, "expires_at", &self.expires_at)?;
        out.put("id", &self.id)?;
        out.put("key", &self.key)?;
        out.put("key_prefix", &self.key_prefix)?;
        out.put("name", &self.name)?;
        out.put("scopes", &self.scopes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateApiKeyResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateApiKeyResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
