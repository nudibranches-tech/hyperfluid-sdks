// this file is @generated
use super::{
    code_repository_provider_dto::CodeRepositoryProviderDto, code_secret_ref_dto::CodeSecretRefDto,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CodeRepositoryInput {
    /// Branch to start from; absent = the remote default.
    pub base_ref: Option<Option<String>>,

    pub credential: Option<Option<CodeSecretRefDto>>,

    /// The clone directory, a DNS label unique in the session; absent =
    /// derived from the URL's last segment.
    pub name: Option<Option<String>>,

    pub provider: CodeRepositoryProviderDto,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeRepositoryInput {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(provider: impl Into<CodeRepositoryProviderDto>, url: impl Into<String>) -> Self {
        Self {
            base_ref: None,
            credential: None,
            name: None,
            provider: provider.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `base_ref`.
    #[must_use]
    pub fn base_ref(mut self, base_ref: impl Into<String>) -> Self {
        self.base_ref = Some(Some(base_ref.into()));
        self
    }

    /// Sends `base_ref` as `null`, clearing it.
    #[must_use]
    pub fn clear_base_ref(mut self) -> Self {
        self.base_ref = Some(None);
        self
    }

    /// Sets `credential`.
    #[must_use]
    pub fn credential(mut self, credential: impl Into<CodeSecretRefDto>) -> Self {
        self.credential = Some(Some(credential.into()));
        self
    }

    /// Sends `credential` as `null`, clearing it.
    #[must_use]
    pub fn clear_credential(mut self) -> Self {
        self.credential = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CodeRepositoryInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("base_ref")?;
        let field_1 = fields.nullable("credential")?;
        let field_2 = fields.nullable("name")?;
        let field_3 = fields.required("provider")?;
        let field_4 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_ref: field_0,
            credential: field_1,
            name: field_2,
            provider: field_3,
            url: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeRepositoryInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_ref", &self.base_ref)?;
        crate::models::codec::put_some(out, "credential", &self.credential)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("provider", &self.provider)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeRepositoryInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeRepositoryInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
