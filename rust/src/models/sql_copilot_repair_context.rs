// this file is @generated

/// A SQL statement that failed and why, for the copilot to explain and fix
/// instead of starting over.
#[derive(Clone, Debug, PartialEq)]
pub struct SqlCopilotRepairContext {
    /// The engine's error. Only its beginning is given to the model.
    pub error: String,

    /// The statement that failed, at most 6000 characters.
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
