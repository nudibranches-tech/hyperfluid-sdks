// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_metadata::PipelineMetadata;

/// Connector-based ingest pipeline request: run an opendata connector and load
/// the result into an Iceberg table in the Trino catalog of the destination
/// data container (`data_container_id`).
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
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
    #[serde(flatten)]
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
