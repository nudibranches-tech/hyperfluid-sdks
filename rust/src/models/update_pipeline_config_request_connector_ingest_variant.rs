// this file is @generated

/// An open data import run by a connector.
#[derive(Clone, Debug, PartialEq)]
pub struct UpdatePipelineConfigRequestConnectorIngestVariant {
    pub connector_slug: String,

    pub data_container_id: uuid::Uuid,

    pub params: std::collections::HashMap<String, serde_json::Value>,

    pub schedule: Option<String>,

    pub schema_name: String,

    pub table_name: String,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdatePipelineConfigRequestConnectorIngestVariant {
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
            r#type: "connector_ingest".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(schedule.into());
        self
    }
}

impl crate::models::codec::Decode for UpdatePipelineConfigRequestConnectorIngestVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connector_slug")?;
        let field_1 = fields.required("data_container_id")?;
        let field_2 = fields.required("params")?;
        let field_3 = fields.optional("schedule")?;
        let field_4 = fields.required("schema_name")?;
        let field_5 = fields.required("table_name")?;
        let field_6 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            connector_slug: field_0,
            data_container_id: field_1,
            params: field_2,
            schedule: field_3,
            schema_name: field_4,
            table_name: field_5,
            r#type: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdatePipelineConfigRequestConnectorIngestVariant {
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
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdatePipelineConfigRequestConnectorIngestVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdatePipelineConfigRequestConnectorIngestVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
