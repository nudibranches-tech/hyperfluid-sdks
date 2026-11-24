// this file is @generated

/// Audit payload for a Red Team repository registration (ADR-0066). The actor
/// is the enclosing request's `oauth_id`; ids and the tracked ref only.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRepositoryRegisteredLog {
    /// The registrant attested the organization is authorised to audit it.
    pub attested: bool,

    pub harbor_id: uuid::Uuid,

    pub repository_id: uuid::Uuid,

    /// The organization SCM secret registered with it; absent for an
    /// anonymous public clone.
    pub scm_secret_id: Option<uuid::Uuid>,

    pub tracked_ref: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRepositoryRegisteredLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attested: bool,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        tracked_ref: impl Into<String>,
    ) -> Self {
        Self {
            attested,
            harbor_id,
            repository_id,
            scm_secret_id: None,
            tracked_ref: tracked_ref.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRepositoryRegisteredLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attested")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("repository_id")?;
        let field_3 = fields.optional("scm_secret_id")?;
        let field_4 = fields.required("tracked_ref")?;
        let rest = fields.rest()?;
        Ok(Self {
            attested: field_0,
            harbor_id: field_1,
            repository_id: field_2,
            scm_secret_id: field_3,
            tracked_ref: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRepositoryRegisteredLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attested", &self.attested)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("repository_id", &self.repository_id)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        out.put("tracked_ref", &self.tracked_ref)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRepositoryRegisteredLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRepositoryRegisteredLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
