// this file is @generated
use serde::{Deserialize, Serialize};

use super::data_dock_catalog_kind::DataDockCatalogKind;

/// One connector the platform can provision from user-supplied credentials.
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct TrinoConnectorDescriptorResponse {
    #[serde(skip_serializing_if = "Option::is_none")]
    pub catalog_kind: Option<DataDockCatalogKind>,

    /// The Trino connector id — `mysql`, `postgresql`, … Also the `kind`
    /// string a catalog reports, and the URL segment of its detail page.
    pub connector_kind: String,

    /// The documentation page these property names were read off, for the
    /// Trino version actually deployed.
    pub docs_url: String,

    /// Coarse grouping for the connector picker: `jdbc`, `lakehouse`,
    /// `nosql`, `streaming`.
    pub family: String,

    /// JSON Schema of the credential bundle, in the shape the console's
    /// existing schema-driven form renderer consumes: `{properties, required}`
    /// with `title`, `description`, `default` and `format` per property.
    ///
    /// `format: "password"` marks a value that must be entered masked and
    /// never rendered back; `format: "textarea"` a multi-line one.
    pub params_schema: serde_json::Value,

    /// Whether this connector can also be backed by a Hyperfluid-managed
    /// instance instead of user-supplied credentials. True only for
    /// `postgresql` today (the DBaaS viewer-user path).
    ///
    /// The console offers a managed/external choice from this, rather than
    /// from a hardcoded `kind === "Postgresql"`: with the literal, the next
    /// connector added by epic #3559 would open on a "Managed instance" tab
    /// that renders nothing.
    pub supports_managed_credentials: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TrinoConnectorDescriptorResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connector_kind: impl Into<String>,
        docs_url: impl Into<String>,
        family: impl Into<String>,
        params_schema: serde_json::Value,
        supports_managed_credentials: bool,
    ) -> Self {
        Self {
            catalog_kind: None,
            connector_kind: connector_kind.into(),
            docs_url: docs_url.into(),
            family: family.into(),
            params_schema,
            supports_managed_credentials,
            extra: serde_json::Map::new(),
        }
    }
}
