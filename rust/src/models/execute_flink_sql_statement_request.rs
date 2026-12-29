// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct ExecuteFlinkSqlStatementRequest {
    /// One SQL statement, at most 64 KiB.
    pub statement: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteFlinkSqlStatementRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(statement: impl Into<String>) -> Self {
        Self {
            statement: statement.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExecuteFlinkSqlStatementRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("statement")?;
        let rest = fields.rest()?;
        Ok(Self {
            statement: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExecuteFlinkSqlStatementRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("statement", &self.statement)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExecuteFlinkSqlStatementRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExecuteFlinkSqlStatementRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
