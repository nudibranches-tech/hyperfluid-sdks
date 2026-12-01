// this file is @generated
use super::{
    code_repository_provider_dto::CodeRepositoryProviderDto, code_secret_ref_dto::CodeSecretRefDto,
};

/// One repository of a session, cloned into `/workspace/<name>`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeRepositoryDto {
    pub base_ref: Option<String>,

    /// The working branch; absent until the operator generated it.
    pub branch: Option<String>,

    /// The sandbox reported the clone on its working branch.
    pub cloned: bool,

    pub credential: Option<CodeSecretRefDto>,

    /// The clone directory and the key of the per-repository routes.
    pub name: String,

    pub provider: CodeRepositoryProviderDto,

    /// Its title, when the agent or the console recorded one.
    pub pull_request_title: Option<String>,

    /// The last pull request opened from its working branch.
    pub pull_request_url: Option<String>,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeRepositoryDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        cloned: bool,
        name: impl Into<String>,
        provider: impl Into<CodeRepositoryProviderDto>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            base_ref: None,
            branch: None,
            cloned,
            credential: None,
            name: name.into(),
            provider: provider.into(),
            pull_request_title: None,
            pull_request_url: None,
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeRepositoryDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("base_ref")?;
        let field_1 = fields.optional("branch")?;
        let field_2 = fields.required("cloned")?;
        let field_3 = fields.optional("credential")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("provider")?;
        let field_6 = fields.optional("pull_request_title")?;
        let field_7 = fields.optional("pull_request_url")?;
        let field_8 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_ref: field_0,
            branch: field_1,
            cloned: field_2,
            credential: field_3,
            name: field_4,
            provider: field_5,
            pull_request_title: field_6,
            pull_request_url: field_7,
            url: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeRepositoryDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "base_ref", &self.base_ref)?;
        crate::models::codec::put_some(out, "branch", &self.branch)?;
        out.put("cloned", &self.cloned)?;
        crate::models::codec::put_some(out, "credential", &self.credential)?;
        out.put("name", &self.name)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "pull_request_title", &self.pull_request_title)?;
        crate::models::codec::put_some(out, "pull_request_url", &self.pull_request_url)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeRepositoryDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeRepositoryDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
