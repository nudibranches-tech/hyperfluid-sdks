// this file is @generated

/// Edit an open data import run by a connector.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdateConnectorIngestRequest {
    pub connector_slug: String,

    pub data_container_id: uuid::Uuid,

    pub params: std::collections::HashMap<String, serde_json::Value>,

    pub schedule: Option<String>,

    pub schema_name: String,

    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateConnectorIngestRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connector_slug: impl Into<String>,
        data_container_id: uuid::Uuid,
        params: std::collections::HashMap<String, serde_json::Value>,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            connector_slug: connector_slug.into(),
            data_container_id,
            params,
            schedule: None,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateConnectorIngestRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connector_slug")?;
        let field_1 = fields.required("data_container_id")?;
        let field_2 = fields.required("params")?;
        let field_3 = fields.optional("schedule")?;
        let field_4 = fields.required("schema_name")?;
        let field_5 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            connector_slug: field_0,
            data_container_id: field_1,
            params: field_2,
            schedule: field_3,
            schema_name: field_4,
            table_name: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateConnectorIngestRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connector_slug", &self.connector_slug)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("params", &self.params)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateConnectorIngestRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateConnectorIngestRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
