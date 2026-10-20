// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    iceberg_column_definition::IcebergColumnDefinition, medallion_tier::MedallionTier, value::Value,
};

/// Request to create an Iceberg table. The backend renders the DDL from
/// `columns`, saves the metadata and materializes the TrinoTable CRD from the
/// same input. `columns` is required: a request without it gets a 400.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreateIcebergTableMetadataRequest {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub columns: Option<Vec<IcebergColumnDefinition>>,

    /// Ignored: the DDL is rendered from `columns`.
    #[deprecated]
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
        #[allow(deprecated)]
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

    /// Sets `columns`.
    #[must_use]
    pub fn columns(mut self, columns: impl Into<Vec<IcebergColumnDefinition>>) -> Self {
        self.columns = Some(columns.into());
        self
    }

    /// Sets `ddl_statement`.
    #[must_use]
    #[deprecated]
    #[allow(deprecated)]
    pub fn ddl_statement(mut self, ddl_statement: impl Into<String>) -> Self {
        self.ddl_statement = Some(ddl_statement.into());
        self
    }

    /// Sets `medallion_tier`.
    #[must_use]
    pub fn medallion_tier(mut self, medallion_tier: impl Into<MedallionTier>) -> Self {
        self.medallion_tier = Some(medallion_tier.into());
        self
    }

    /// Sets `partition_by`.
    #[must_use]
    pub fn partition_by(mut self, partition_by: impl Into<Vec<String>>) -> Self {
        self.partition_by = Some(partition_by.into());
        self
    }

    /// Sets `primary_key`.
    #[must_use]
    pub fn primary_key(mut self, primary_key: impl Into<Vec<String>>) -> Self {
        self.primary_key = Some(primary_key.into());
        self
    }

    /// Sets `sort_order`.
    #[must_use]
    pub fn sort_order(mut self, sort_order: impl Into<Vec<String>>) -> Self {
        self.sort_order = Some(sort_order.into());
        self
    }

    /// Sets `table_properties`.
    #[must_use]
    pub fn table_properties(mut self, table_properties: impl Into<Value>) -> Self {
        self.table_properties = Some(table_properties.into());
        self
    }
}
