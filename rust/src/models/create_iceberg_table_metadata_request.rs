// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    iceberg_column_definition::IcebergColumnDefinition, medallion_tier::MedallionTier, value::Value,
};

/// Request to create Iceberg table metadata.
///
/// The modern flow is structured: the client sends `columns`,
/// `medallion_tier`, and optional partitioning/sort/properties; the backend
/// generates the DDL, executes it, saves metadata, and materializes the
/// TrinoTable CRD from the same structured input.
///
/// `ddl_statement` is kept as an optional backward-compatibility field for
/// callers that still generate DDL client-side. When both are present,
/// structured fields win and `ddl_statement` is ignored.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateIcebergTableMetadataRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub columns: Option<Vec<IcebergColumnDefinition>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub ddl_statement: Option<String>,

    pub description: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub medallion_tier: Option<MedallionTier>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub partition_by: Option<Vec<String>>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub primary_key: Option<Vec<String>>,

    pub schema_id: uuid::Uuid,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub sort_order: Option<Vec<String>>,

    pub table_name: String,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub table_properties: Option<Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateIcebergTableMetadataRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        description: impl Into<String>,
        schema_id: uuid::Uuid,
        table_name: impl Into<String>,
    ) -> Self {
        Self {
            columns: None,
            ddl_statement: None,
            description: description.into(),
            medallion_tier: None,
            partition_by: None,
            primary_key: None,
            schema_id,
            sort_order: None,
            table_name: table_name.into(),
            table_properties: None,
            extra: serde_json::Map::new(),
        }
    }
}
