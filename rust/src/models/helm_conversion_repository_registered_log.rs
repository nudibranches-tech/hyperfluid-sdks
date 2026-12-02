// this file is @generated

/// Audit payload for a Helm Conversion repository registration (ADR-0072).
/// The actor is the enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionRepositoryRegisteredLog {
    pub clone_secret_id: uuid::Uuid,

    pub default_ref: String,

    pub harbor_id: uuid::Uuid,

    pub repository_id: uuid::Uuid,

    /// `verified` or `unverified`; absent without a write secret.
    pub token_scope: Option<String>,

    pub write_secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionRepositoryRegisteredLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clone_secret_id: uuid::Uuid,
        default_ref: impl Into<String>,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
    ) -> Self {
        Self {
            clone_secret_id,
            default_ref: default_ref.into(),
            harbor_id,
            repository_id,
            token_scope: None,
            write_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionRepositoryRegisteredLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clone_secret_id")?;
        let field_1 = fields.required("default_ref")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("repository_id")?;
        let field_4 = fields.optional("token_scope")?;
        let field_5 = fields.optional("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            clone_secret_id: field_0,
            default_ref: field_1,
            harbor_id: field_2,
            repository_id: field_3,
            token_scope: field_4,
            write_secret_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionRepositoryRegisteredLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clone_secret_id", &self.clone_secret_id)?;
        out.put("default_ref", &self.default_ref)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::put_some(out, "token_scope", &self.token_scope)?;
        crate::models::codec::put_some(out, "write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionRepositoryRegisteredLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionRepositoryRegisteredLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
