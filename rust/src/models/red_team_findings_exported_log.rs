// this file is @generated

/// Audit payload for an export of a Red Team run's findings. The actor is
/// the enclosing request's `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RedTeamFindingsExportedLog {
    /// How many records the export carried.
    pub findings: i32,

    /// `sarif` or `json`.
    pub format: String,

    pub harbor_id: uuid::Uuid,

    pub repository_id: uuid::Uuid,

    pub run_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RedTeamFindingsExportedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        findings: i32,
        format: impl Into<String>,
        harbor_id: uuid::Uuid,
        repository_id: uuid::Uuid,
        run_id: uuid::Uuid,
    ) -> Self {
        Self {
            findings,
            format: format.into(),
            harbor_id,
            repository_id,
            run_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RedTeamFindingsExportedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("findings")?;
        let field_1 = fields.required("format")?;
        let field_2 = fields.required("harbor_id")?;
        let field_3 = fields.required("repository_id")?;
        let field_4 = fields.required("run_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            findings: field_0,
            format: field_1,
            harbor_id: field_2,
            repository_id: field_3,
            run_id: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RedTeamFindingsExportedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("findings", &self.findings)?;
        out.put("format", &self.format)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("repository_id", &self.repository_id)?;
        out.put("run_id", &self.run_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RedTeamFindingsExportedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RedTeamFindingsExportedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
