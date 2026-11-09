// this file is @generated
use super::pipeline_metadata::PipelineMetadata;

/// Connector-based ingest pipeline request: run an opendata connector and load
/// the result into an Iceberg table in the Trino catalog of the destination
/// data container (`data_container_id`).
#[derive(Clone, Debug, PartialEq)]
pub struct CreateConnectorIngestRequest {
    /// Connector slug, e.g. `"world_bank"` or `"overture_places"`.
    pub connector_slug: String,

    /// Destination Iceberg data container UUID; its Trino catalog receives the
    /// table the connector data is loaded into.
    pub data_container_id: uuid::Uuid,

    /// Connector-specific parameters as a JSON object.
    /// The shape is described by the connector's `params_schema` field from the
    /// `/api/v1/opendata/connectors` endpoint.
    pub params: std::collections::HashMap<String, serde_json::Value>,

    pub pipeline: PipelineMetadata,

    /// Trino schema name for the destination table.
    pub schema_name: String,

    /// Trino table name to create (full-refresh each run).
    pub table_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateConnectorIngestRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connector_slug: impl Into<String>,
        data_container_id: uuid::Uuid,
        params: std::collections::HashMap<String, serde_json::Value>,
        pipeline: PipelineMetadata,
        schema_name: impl Into<String>,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            connector_slug: connector_slug.into(),
            data_container_id,
            params,
            pipeline,
            schema_name: schema_name.into(),
            table_name: table_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateConnectorIngestRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connector_slug")?;
        let field_1 = fields.required("data_container_id")?;
        let field_2 = fields.required("params")?;
        let field_3 = fields.required("pipeline")?;
        let field_4 = fields.required("schema_name")?;
        let field_5 = fields.required("table_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            connector_slug: field_0,
            data_container_id: field_1,
            params: field_2,
            pipeline: field_3,
            schema_name: field_4,
            table_name: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateConnectorIngestRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connector_slug", &self.connector_slug)?;
        out.put("data_container_id", &self.data_container_id)?;
        out.put("params", &self.params)?;
        out.put("pipeline", &self.pipeline)?;
        out.put("schema_name", &self.schema_name)?;
        out.put("table_name", &self.table_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateConnectorIngestRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateConnectorIngestRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
