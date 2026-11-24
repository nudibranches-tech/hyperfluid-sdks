// this file is @generated
use super::red_team_scm_provider::RedTeamScmProvider;

/// `POST /repositories`: register a repository with its tracked branch.
#[derive(Clone, Debug, PartialEq)]
pub struct RegisterRedTeamRepositoryRequest {
    /// The registrant attests the organization is authorised to audit this
    /// repository. Must be `true`; recorded in the audit log.
    pub attestation: bool,

    pub provider: RedTeamScmProvider,

    /// An organization-scoped `scm_credential` secret that reads the
    /// repository. Required unless the `red_team_public_repositories` rule
    /// allows an anonymous clone; always required on the in-cluster forge.
    pub scm_secret_id: Option<Option<uuid::Uuid>>,

    /// The branch whose runs build the environment's findings (D9).
    pub tracked_ref: String,

    /// The clone URL: `https://…` with no userinfo, query or fragment
    /// (`http://` only for the in-cluster forge).
    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RegisterRedTeamRepositoryRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attestation: bool,
        provider: impl Into<RedTeamScmProvider>,
        tracked_ref: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            attestation,
            provider: provider.into(),
            scm_secret_id: None,
            tracked_ref: tracked_ref.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `scm_secret_id`.
    #[must_use]
    pub fn scm_secret_id(mut self, scm_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.scm_secret_id = Some(Some(scm_secret_id.into()));
        self
    }

    /// Sends `scm_secret_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_scm_secret_id(mut self) -> Self {
        self.scm_secret_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RegisterRedTeamRepositoryRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attestation")?;
        let field_1 = fields.required("provider")?;
        let field_2 = fields.nullable("scm_secret_id")?;
        let field_3 = fields.required("tracked_ref")?;
        let field_4 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            attestation: field_0,
            provider: field_1,
            scm_secret_id: field_2,
            tracked_ref: field_3,
            url: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RegisterRedTeamRepositoryRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attestation", &self.attestation)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        out.put("tracked_ref", &self.tracked_ref)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RegisterRedTeamRepositoryRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RegisterRedTeamRepositoryRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
