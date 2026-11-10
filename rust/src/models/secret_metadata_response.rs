// this file is @generated
use super::{secret_scope::SecretScope, secret_type::SecretType};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SecretMetadataResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub description: Option<String>,

    pub id: uuid::Uuid,

    pub name: String,

    /// Set only for user-scoped secrets: the owning principal's oidc sub, which
    /// is also the second segment of `name` (`users/<owner_user_id>/<leaf>`).
    pub owner_user_id: Option<uuid::Uuid>,

    pub scope: SecretScope,

    pub secret_path: String,

    pub secret_type: SecretType,

    pub tags: Vec<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SecretMetadataResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        scope: impl Into<SecretScope>,
        secret_path: impl Into<String>,
        secret_type: impl Into<SecretType>,
        tags: Vec<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            created_at,
            created_by,
            description: None,
            id,
            name: name.into(),
            owner_user_id: None,
            scope: scope.into(),
            secret_path: secret_path.into(),
            secret_type: secret_type.into(),
            tags,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SecretMetadataResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.optional("description")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.optional("owner_user_id")?;
        let field_6 = fields.required("scope")?;
        let field_7 = fields.required("secret_path")?;
        let field_8 = fields.required("secret_type")?;
        let field_9 = fields.required("tags")?;
        let field_10 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            description: field_2,
            id: field_3,
            name: field_4,
            owner_user_id: field_5,
            scope: field_6,
            secret_path: field_7,
            secret_type: field_8,
            tags: field_9,
            updated_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SecretMetadataResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("id", &self.id)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "owner_user_id", &self.owner_user_id)?;
        out.put("scope", &self.scope)?;
        out.put("secret_path", &self.secret_path)?;
        out.put("secret_type", &self.secret_type)?;
        out.put("tags", &self.tags)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SecretMetadataResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SecretMetadataResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
