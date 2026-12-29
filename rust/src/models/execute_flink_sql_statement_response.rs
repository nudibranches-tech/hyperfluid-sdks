// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ExecuteFlinkSqlStatementResponse {
    pub operation_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ExecuteFlinkSqlStatementResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(operation_id: uuid::Uuid) -> Self {
        Self {
            operation_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ExecuteFlinkSqlStatementResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("operation_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            operation_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ExecuteFlinkSqlStatementResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("operation_id", &self.operation_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ExecuteFlinkSqlStatementResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ExecuteFlinkSqlStatementResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
