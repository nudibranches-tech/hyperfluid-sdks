// this file is @generated

/// Audit payload for a requested Red Team run. Never a finding, a URL or a
/// ref: the run row holds those.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamRunRequestedLog {
    pub harbor_id: uuid::Uuid,

    /// `tracked` or `ad_hoc`.
    pub lineage: String,

    pub repository_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    pub scm_secret_id: Option<uuid::Uuid>,

    /// `manual`, `schedule`, `retest` or `api`.
    pub trigger: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamRunRequestedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_id: uuid::Uuid,
        lineage: impl Into<String>,
        repository_id: uuid::Uuid,
        run_id: uuid::Uuid,
        trigger: impl Into<String>,
    ) -> Self {
        Self {
            harbor_id,
            lineage: lineage.into(),
            repository_id,
            run_id,
            scm_secret_id: None,
            trigger: trigger.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamRunRequestedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("harbor_id")?;
        let field_1 = fields.required("lineage")?;
        let field_2 = fields.required("repository_id")?;
        let field_3 = fields.required("run_id")?;
        let field_4 = fields.optional("scm_secret_id")?;
        let field_5 = fields.required("trigger")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            lineage: field_1,
            repository_id: field_2,
            run_id: field_3,
            scm_secret_id: field_4,
            trigger: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamRunRequestedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("harbor_id", &self.harbor_id)?;
        out.put("lineage", &self.lineage)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::put_some(out, "scm_secret_id", &self.scm_secret_id)?;
        out.put("trigger", &self.trigger)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamRunRequestedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamRunRequestedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
