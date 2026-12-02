// this file is @generated
use super::red_team_scm_provider::RedTeamScmProvider;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionRepositoryResponse {
    /// A run in flight on this repository, if any.
    pub active_run_id: Option<uuid::Uuid>,

    /// The customer's consent to pull requests, on top of the organization's
    /// `helm_conversion_pull_requests` rule.
    pub allow_pull_requests: bool,

    pub attested_at: chrono::DateTime<chrono::Utc>,

    pub attested_by: uuid::Uuid,

    pub clone_secret_id: uuid::Uuid,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub default_ref: String,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub provider: RedTeamScmProvider,

    pub pull_requests_consented_at: Option<chrono::DateTime<chrono::Utc>>,

    pub pull_requests_consented_by: Option<uuid::Uuid>,

    /// `verified`: the forge said the write token reaches this repository
    /// only. `unverified`: the forge could not say.
    pub token_scope: Option<String>,

    pub url: String,

    pub write_secret_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow_pull_requests: bool,
        attested_at: chrono::DateTime<chrono::Utc>,
        attested_by: uuid::Uuid,
        clone_secret_id: uuid::Uuid,
        created_at: chrono::DateTime<chrono::Utc>,
        default_ref: impl Into<String>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        provider: impl Into<RedTeamScmProvider>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            active_run_id: None,
            allow_pull_requests,
            attested_at,
            attested_by,
            clone_secret_id,
            created_at,
            default_ref: default_ref.into(),
            harbor_id,
            id,
            organization_id,
            provider: provider.into(),
            pull_requests_consented_at: None,
            pull_requests_consented_by: None,
            token_scope: None,
            url: url.into(),
            write_secret_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionRepositoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("active_run_id")?;
        let field_1 = fields.required("allow_pull_requests")?;
        let field_2 = fields.required("attested_at")?;
        let field_3 = fields.required("attested_by")?;
        let field_4 = fields.required("clone_secret_id")?;
        let field_5 = fields.required("created_at")?;
        let field_6 = fields.required("default_ref")?;
        let field_7 = fields.required("harbor_id")?;
        let field_8 = fields.required("id")?;
        let field_9 = fields.required("organization_id")?;
        let field_10 = fields.required("provider")?;
        let field_11 = fields.optional("pull_requests_consented_at")?;
        let field_12 = fields.optional("pull_requests_consented_by")?;
        let field_13 = fields.optional("token_scope")?;
        let field_14 = fields.required("url")?;
        let field_15 = fields.optional("write_secret_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_run_id: field_0,
            allow_pull_requests: field_1,
            attested_at: field_2,
            attested_by: field_3,
            clone_secret_id: field_4,
            created_at: field_5,
            default_ref: field_6,
            harbor_id: field_7,
            id: field_8,
            organization_id: field_9,
            provider: field_10,
            pull_requests_consented_at: field_11,
            pull_requests_consented_by: field_12,
            token_scope: field_13,
            url: field_14,
            write_secret_id: field_15,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionRepositoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "active_run_id", &self.active_run_id)?;
        out.put("allow_pull_requests", &self.allow_pull_requests)?;
        out.put("attested_at", &self.attested_at)?;
        out.put("attested_by", &self.attested_by)?;
        out.put("clone_secret_id", &self.clone_secret_id)?;
        out.put("created_at", &self.created_at)?;
        out.put("default_ref", &self.default_ref)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(
            out,
            "pull_requests_consented_at",
            &self.pull_requests_consented_at,
        )?;
        crate::models::codec::put_some(
            out,
            "pull_requests_consented_by",
            &self.pull_requests_consented_by,
        )?;
        crate::models::codec::put_some(out, "token_scope", &self.token_scope)?;
        out.put("url", &self.url)?;
        crate::models::codec::put_some(out, "write_secret_id", &self.write_secret_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionRepositoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionRepositoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
