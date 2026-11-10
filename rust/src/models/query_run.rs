// this file is @generated
use super::{
    query_result::QueryResult, query_run_error::QueryRunError, query_run_status::QueryRunStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct QueryRun {
    pub error: Option<QueryRunError>,

    pub query_id: uuid::Uuid,

    pub result: Option<QueryResult>,

    pub status: QueryRunStatus,

    /// The timeout the run executes with, in seconds. Absent when this
    /// console instance no longer tracks the run.
    pub timeout_seconds: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl QueryRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(query_id: uuid::Uuid, status: impl Into<QueryRunStatus>) -> Self {
        Self {
            error: None,
            query_id,
            result: None,
            status: status.into(),
            timeout_seconds: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for QueryRun {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error")?;
        let field_1 = fields.required("query_id")?;
        let field_2 = fields.optional("result")?;
        let field_3 = fields.required("status")?;
        let field_4 = fields.optional("timeout_seconds")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            query_id: field_1,
            result: field_2,
            status: field_3,
            timeout_seconds: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for QueryRun {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("query_id", &self.query_id)?;
        crate::models::codec::put_some(out, "result", &self.result)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "timeout_seconds", &self.timeout_seconds)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for QueryRun {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for QueryRun {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
