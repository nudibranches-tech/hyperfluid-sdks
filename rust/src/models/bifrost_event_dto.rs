// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct BifrostEventDto {
    pub bytes_scanned: Option<i64>,

    pub data_dock_id: Option<uuid::Uuid>,

    pub duration_ms: Option<i64>,

    pub error_type: Option<String>,

    pub principal_id: Option<String>,

    pub principal_name: Option<String>,

    pub principal_type: Option<String>,

    pub protocol: Option<String>,

    pub query_fingerprint: Option<String>,

    pub query_id: Option<String>,

    pub rows_returned: Option<i64>,

    pub status: Option<String>,

    pub table: Option<String>,

    /// RFC3339 timestamp.
    pub ts: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BifrostEventDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ts: impl Into<String>) -> Self {
        Self {
            bytes_scanned: None,
            data_dock_id: None,
            duration_ms: None,
            error_type: None,
            principal_id: None,
            principal_name: None,
            principal_type: None,
            protocol: None,
            query_fingerprint: None,
            query_id: None,
            rows_returned: None,
            status: None,
            table: None,
            ts: ts.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for BifrostEventDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("bytes_scanned")?;
        let field_1 = fields.optional("data_dock_id")?;
        let field_2 = fields.optional("duration_ms")?;
        let field_3 = fields.optional("error_type")?;
        let field_4 = fields.optional("principal_id")?;
        let field_5 = fields.optional("principal_name")?;
        let field_6 = fields.optional("principal_type")?;
        let field_7 = fields.optional("protocol")?;
        let field_8 = fields.optional("query_fingerprint")?;
        let field_9 = fields.optional("query_id")?;
        let field_10 = fields.optional("rows_returned")?;
        let field_11 = fields.optional("status")?;
        let field_12 = fields.optional("table")?;
        let field_13 = fields.required("ts")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes_scanned: field_0,
            data_dock_id: field_1,
            duration_ms: field_2,
            error_type: field_3,
            principal_id: field_4,
            principal_name: field_5,
            principal_type: field_6,
            protocol: field_7,
            query_fingerprint: field_8,
            query_id: field_9,
            rows_returned: field_10,
            status: field_11,
            table: field_12,
            ts: field_13,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BifrostEventDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "bytes_scanned", &self.bytes_scanned)?;
        crate::models::codec::put_some(out, "data_dock_id", &self.data_dock_id)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "error_type", &self.error_type)?;
        crate::models::codec::put_some(out, "principal_id", &self.principal_id)?;
        crate::models::codec::put_some(out, "principal_name", &self.principal_name)?;
        crate::models::codec::put_some(out, "principal_type", &self.principal_type)?;
        crate::models::codec::put_some(out, "protocol", &self.protocol)?;
        crate::models::codec::put_some(out, "query_fingerprint", &self.query_fingerprint)?;
        crate::models::codec::put_some(out, "query_id", &self.query_id)?;
        crate::models::codec::put_some(out, "rows_returned", &self.rows_returned)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "table", &self.table)?;
        out.put("ts", &self.ts)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BifrostEventDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BifrostEventDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
