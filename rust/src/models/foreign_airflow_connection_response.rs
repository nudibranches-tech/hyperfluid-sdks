// this file is @generated
use super::foreign_connection_reachability::ForeignConnectionReachability;

/// One foreign row: exactly what the operator publishes (D8), plus the verdict.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForeignAirflowConnectionResponse {
    pub conn_id: String,

    pub conn_type: String,

    pub host: Option<String>,

    pub port: Option<i32>,

    pub reachability: ForeignConnectionReachability,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForeignAirflowConnectionResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        conn_id: impl Into<String>,
        conn_type: impl Into<String>,
        reachability: impl Into<ForeignConnectionReachability>,
    ) -> Self {
        Self {
            conn_id: conn_id.into(),
            conn_type: conn_type.into(),
            host: None,
            port: None,
            reachability: reachability.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForeignAirflowConnectionResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("conn_id")?;
        let field_1 = fields.required("conn_type")?;
        let field_2 = fields.optional("host")?;
        let field_3 = fields.optional("port")?;
        let field_4 = fields.required("reachability")?;
        let rest = fields.rest()?;
        Ok(Self {
            conn_id: field_0,
            conn_type: field_1,
            host: field_2,
            port: field_3,
            reachability: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForeignAirflowConnectionResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("conn_id", &self.conn_id)?;
        out.put("conn_type", &self.conn_type)?;
        crate::models::codec::put_some(out, "host", &self.host)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("reachability", &self.reachability)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForeignAirflowConnectionResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForeignAirflowConnectionResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
