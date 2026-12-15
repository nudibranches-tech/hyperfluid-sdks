// this file is @generated
use super::{
    code_repository_provider_dto::CodeRepositoryProviderDto, code_secret_ref_dto::CodeSecretRefDto,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CodeRepositoryInput {
    /// Branch to start from; absent = the remote default.
    pub base_ref: Option<Option<String>>,

    /// The working branch, created from `base_ref` when it does not exist
    /// yet; absent = a branch the operator generates. A git ref: letters,
    /// digits, `.`, `_`, `-` and `/`, at most 255 characters, not starting
    /// with `-`, not holding `..`, not ending in `.lock` or `/`.
    pub branch: Option<Option<String>>,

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
            branch: None,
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

    /// Sets `branch`.
    #[must_use]
    pub fn branch(mut self, branch: impl Into<String>) -> Self {
        self.branch = Some(Some(branch.into()));
        self
    }

    /// Sends `branch` as `null`, clearing it.
    #[must_use]
    pub fn clear_branch(mut self) -> Self {
        self.branch = Some(None);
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
        let field_1 = fields.nullable("branch")?;
        let field_2 = fields.nullable("credential")?;
        let field_3 = fields.nullable("name")?;
        let field_4 = fields.required("provider")?;
        let field_5 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            base_ref: field_0,
            branch: field_1,
            credential: field_2,
            name: field_3,
            provider: field_4,
            url: field_5,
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
        crate::models::codec::put_some(out, "branch", &self.branch)?;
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
