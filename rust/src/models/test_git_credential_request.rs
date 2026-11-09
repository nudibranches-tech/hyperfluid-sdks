// this file is @generated
use super::git_provider::GitProvider;

#[derive(Clone, Debug, PartialEq)]
pub struct TestGitCredentialRequest {
    /// The instance, as the source would name it. Absent means the provider's
    /// public instance, or the environment's own Forgejo.
    pub base_url: Option<Option<String>>,

    /// Name of the Git Credential secret.
    pub credential: String,

    pub provider: GitProvider,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TestGitCredentialRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(credential: impl Into<String>, provider: impl Into<GitProvider>) -> Self {
        Self {
            base_url: None,
            credential: credential.into(),
            provider: provider.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_url`.
    #[must_use]
    pub fn base_url(mut self, base_url: impl Into<String>) -> Self {
        self.base_url = Some(Some(base_url.into()));
        self
    }

    /// Sends `base_url` as `null`, clearing it.
    #[must_use]
    pub fn clear_base_url(mut self) -> Self {
        self.base_url = Some(None);
        self
    }
}

impl crate::models::codec::Decode for TestGitCredentialRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("base_url")?;
        let field_1 = fields.required("credential")?;
        let field_2 = fields.required("provider")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_url: field_0,
            credential: field_1,
            provider: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TestGitCredentialRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_url", &self.base_url)?;
        out.put("credential", &self.credential)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TestGitCredentialRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TestGitCredentialRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
