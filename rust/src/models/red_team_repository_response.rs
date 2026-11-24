// this file is @generated
use super::red_team_scm_provider::RedTeamScmProvider;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRepositoryResponse {
    /// The run in flight on this repository, if any (one at a time, D7).
    pub active_run_id: Option<uuid::Uuid>,

    pub attested_at: chrono::DateTime<chrono::Utc>,

    pub attested_by: uuid::Uuid,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    pub provider: RedTeamScmProvider,

    pub scm_secret_id: Option<uuid::Uuid>,

    pub tracked_ref: String,

    pub url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRepositoryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attested_at: chrono::DateTime<chrono::Utc>,
        attested_by: uuid::Uuid,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        organization_id: uuid::Uuid,
        provider: impl Into<RedTeamScmProvider>,
        tracked_ref: impl Into<String>,
        url: impl Into<String>,
    ) -> Self {
        Self {
            active_run_id: None,
            attested_at,
            attested_by,
            created_at,
            harbor_id,
            id,
            organization_id,
            provider: provider.into(),
            scm_secret_id: None,
            tracked_ref: tracked_ref.into(),
            url: url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRepositoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("active_run_id")?;
        let field_1 = fields.required("attested_at")?;
        let field_2 = fields.required("attested_by")?;
        let field_3 = fields.required("created_at")?;
        let field_4 = fields.required("harbor_id")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("organization_id")?;
        let field_7 = fields.required("provider")?;
        let field_8 = fields.optional("scm_secret_id")?;
        let field_9 = fields.required("tracked_ref")?;
        let field_10 = fields.required("url")?;
        let rest = fields.rest()?;
        Ok(Self {
            active_run_id: field_0,
            attested_at: field_1,
            attested_by: field_2,
            created_at: field_3,
            harbor_id: field_4,
            id: field_5,
            organization_id: field_6,
            provider: field_7,
            scm_secret_id: field_8,
            tracked_ref: field_9,
            url: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRepositoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "active_run_id", &self.active_run_id)?;
        out.put("attested_at", &self.attested_at)?;
        out.put("attested_by", &self.attested_by)?;
        out.put("created_at", &self.created_at)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("provider", &self.provider)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        out.put("tracked_ref", &self.tracked_ref)?;
        out.put("url", &self.url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRepositoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRepositoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
