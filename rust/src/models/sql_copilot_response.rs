// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SqlCopilotResponse {
    /// Model that produced the SQL.
    pub model: String,

    /// Copilot commentary shown alongside the result (assumptions, caveats).
    pub notes: Option<String>,

    /// No SELECT-only restriction — unlike the dashboards copilot, Tiny
    /// Query is a general SQL IDE (the scheduled-queries feature is built
    /// around INSERT/CTAS rollups), and running the result is still a
    /// separate, explicit action.
    pub sql: String,

    /// Leading-keyword classification of `sql` (SELECT/INSERT/CTAS/DDL/
    /// DELETE/UPDATE/OTHER, see `detect_statement_type`) — lets the frontend
    /// hold the review popover open and flag non-SELECT output instead of
    /// silently dropping it into the editor.
    pub statement_type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SqlCopilotResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        model: impl Into<String>,
        sql: impl Into<String>,
        statement_type: impl Into<String>,
    ) -> Self {
        Self {
            model: model.into(),
            notes: None,
            sql: sql.into(),
            statement_type: statement_type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SqlCopilotResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("model")?;
        let field_1 = fields.optional("notes")?;
        let field_2 = fields.required("sql")?;
        let field_3 = fields.required("statement_type")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            notes: field_1,
            sql: field_2,
            statement_type: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SqlCopilotResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("model", &self.model)?;
        crate::models::codec::put_some(out, "notes", &self.notes)?;
        out.put("sql", &self.sql)?;
        out.put("statement_type", &self.statement_type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SqlCopilotResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SqlCopilotResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
