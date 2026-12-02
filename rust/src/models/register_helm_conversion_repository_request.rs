// this file is @generated
use super::red_team_scm_provider::RedTeamScmProvider;

/// `POST /repositories`.
#[derive(Clone, Debug, PartialEq)]
pub struct RegisterHelmConversionRepositoryRequest {
    /// The registrant attests the organization may convert this repository.
    /// Must be `true`; recorded in the audit log.
    pub attestation: bool,

    /// An organization-scoped `scm_credential` secret that reads the
    /// repository.
    pub clone_secret_id: uuid::Uuid,

    /// The branch a conversion starts from and a pull request targets. A
    /// branch name, never a commit.
    pub default_ref: String,

    pub provider: RedTeamScmProvider,

    /// The clone URL: `https://...` with no userinfo, query or fragment
    /// (`http://` only for the in-cluster forge).
    pub url: String,

    /// An organization-scoped `scm_credential` secret that may push one branch
    /// and open a pull request. It is bound to this repository's URL, must
    /// reach this repository only, and is never used until the repository's
    /// pull-request consent is given.
    pub write_secret_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterHelmConversionRepositoryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attestation: bool,
        clone_secret_id: uuid::Uuid,
        default_ref: impl Into<String>,
        provider: impl Into<RedTeamScmProvider>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            attestation,
            clone_secret_id,
            default_ref: default_ref.into(),
            provider: provider.into(),
            url: url.into(),
            write_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `write_secret_id`.
    #[must_use]
    pub fn write_secret_id(mut self, write_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.write_secret_id = Some(Some(write_secret_id.into()));
        self
    }

    /// Sends `write_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_write_secret_id(mut self) -> Self {
        self.write_secret_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RegisterHelmConversionRepositoryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attestation")?;
        let field_1 = fields.required("clone_secret_id")?;
        let field_2 = fields.required("default_ref")?;
        let field_3 = fields.required("provider")?;
        let field_4 = fields.required("url")?;
        let field_5 = fields.nullable("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            attestation: field_0,
            clone_secret_id: field_1,
            default_ref: field_2,
            provider: field_3,
            url: field_4,
            write_secret_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterHelmConversionRepositoryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attestation", &self.attestation)?;
        out.put("clone_secret_id", &self.clone_secret_id)?;
        out.put("default_ref", &self.default_ref)?;
        out.put("provider", &self.provider)?;
        out.put("url", &self.url)?;
        crate::models::codec::put_some(out, "write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterHelmConversionRepositoryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterHelmConversionRepositoryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
