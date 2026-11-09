// this file is @generated

/// Carries a previously-generated SQL statement back to the model along with
/// why it didn't validate, so the copilot can fix it instead of starting
/// over. Constructed by the handler (not the frontend) when a first
/// generation fails `TinyQueryService::validate_sql` — there is no
/// user-facing "fix it" trigger yet, unlike the dashboards copilot's repair
/// mode, but the shape mirrors it so one is a small addition later.
#[derive(Clone, Debug, PartialEq)]
pub struct SqlCopilotRepairContext {
    pub error: String,

    pub sql: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotRepairContext {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(error: impl Into<String>, sql: impl Into<String>) -> Self {
        Self {
            error: error.into(),
            sql: sql.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SqlCopilotRepairContext {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("error")?;
        let field_1 = fields.required("sql")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            sql: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SqlCopilotRepairContext {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("error", &self.error)?;
        out.put("sql", &self.sql)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SqlCopilotRepairContext {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SqlCopilotRepairContext {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
