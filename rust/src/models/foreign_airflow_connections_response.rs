// this file is @generated
use super::foreign_airflow_connection_response::ForeignAirflowConnectionResponse;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ForeignAirflowConnectionsResponse {
    /// When the operator last saw the inventory change (RFC 3339); absent
    /// until it has published one.
    pub changed_at: Option<String>,

    pub connections: Vec<ForeignAirflowConnectionResponse>,

    /// The operator capped the inventory or stopped its listing early.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForeignAirflowConnectionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(connections: Vec<ForeignAirflowConnectionResponse>, truncated: bool) -> Self {
        Self {
            changed_at: None,
            connections,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ForeignAirflowConnectionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("changed_at")?;
        let field_1 = fields.required("connections")?;
        let field_2 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            changed_at: field_0,
            connections: field_1,
            truncated: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForeignAirflowConnectionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "changed_at", &self.changed_at)?;
        out.put("connections", &self.connections)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForeignAirflowConnectionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForeignAirflowConnectionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
