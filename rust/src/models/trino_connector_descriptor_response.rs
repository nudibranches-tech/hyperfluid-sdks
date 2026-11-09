// this file is @generated
use super::data_dock_catalog_kind::DataDockCatalogKind;

/// One connector the platform can provision from user-supplied credentials.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TrinoConnectorDescriptorResponse {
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

impl crate::models::codec::Decode for TrinoConnectorDescriptorResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("catalog_kind")?;
        let field_1 = fields.required("connector_kind")?;
        let field_2 = fields.required("docs_url")?;
        let field_3 = fields.required("family")?;
        let field_4 = fields.required("params_schema")?;
        let field_5 = fields.required("supports_managed_credentials")?;
        let rest = fields.rest()?;
        Ok(Self {
            catalog_kind: field_0,
            connector_kind: field_1,
            docs_url: field_2,
            family: field_3,
            params_schema: field_4,
            supports_managed_credentials: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TrinoConnectorDescriptorResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "catalog_kind", &self.catalog_kind)?;
        out.put("connector_kind", &self.connector_kind)?;
        out.put("docs_url", &self.docs_url)?;
        out.put("family", &self.family)?;
        out.put("params_schema", &self.params_schema)?;
        out.put(
            "supports_managed_credentials",
            &self.supports_managed_credentials,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TrinoConnectorDescriptorResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TrinoConnectorDescriptorResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
