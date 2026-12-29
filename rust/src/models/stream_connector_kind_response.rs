// this file is @generated
use super::connector_direction_dto::ConnectorDirectionDto;

/// One kind of the closed connector catalog.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StreamConnectorKindResponse {
    /// The JSON Schema of the config member of this kind (`x-config-key` names the member of
    /// the request's `config` object that holds it).
    pub config_schema: std::collections::HashMap<String, serde_json::Value>,

    /// The `tasks_max` a connector of this kind gets when the request leaves it out.
    pub default_tasks_max: i32,

    pub direction: ConnectorDirectionDto,

    pub display_name: String,

    /// The connector dials a host outside the platform: it needs the organization's
    /// `stream_connect_external_endpoints` rule.
    pub external_endpoint: bool,

    /// `postgres-cdc`, `iceberg-sink`, `http-sink`, `s3-sink`, `s3-source`, `jdbc-sink`,
    /// `mqtt-source` or `mqtt-sink`.
    pub kind: String,

    pub license: String,

    /// The most `tasks_max` a connector of this kind accepts.
    pub max_tasks_max: i32,

    pub plugin_version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StreamConnectorKindResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config_schema: std::collections::HashMap<String, serde_json::Value>,
        default_tasks_max: i32,
        direction: impl Into<ConnectorDirectionDto>,
        display_name: impl Into<String>,
        external_endpoint: bool,
        kind: impl Into<String>,
        license: impl Into<String>,
        max_tasks_max: i32,
        plugin_version: impl Into<String>,
    ) -> Self {
        Self {
            config_schema,
            default_tasks_max,
            direction: direction.into(),
            display_name: display_name.into(),
            external_endpoint,
            kind: kind.into(),
            license: license.into(),
            max_tasks_max,
            plugin_version: plugin_version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StreamConnectorKindResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config_schema")?;
        let field_1 = fields.required("default_tasks_max")?;
        let field_2 = fields.required("direction")?;
        let field_3 = fields.required("display_name")?;
        let field_4 = fields.required("external_endpoint")?;
        let field_5 = fields.required("kind")?;
        let field_6 = fields.required("license")?;
        let field_7 = fields.required("max_tasks_max")?;
        let field_8 = fields.required("plugin_version")?;
        let rest = fields.rest()?;
        Ok(Self {
            config_schema: field_0,
            default_tasks_max: field_1,
            direction: field_2,
            display_name: field_3,
            external_endpoint: field_4,
            kind: field_5,
            license: field_6,
            max_tasks_max: field_7,
            plugin_version: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StreamConnectorKindResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config_schema", &self.config_schema)?;
        out.put("default_tasks_max", &self.default_tasks_max)?;
        out.put("direction", &self.direction)?;
        out.put("display_name", &self.display_name)?;
        out.put("external_endpoint", &self.external_endpoint)?;
        out.put("kind", &self.kind)?;
        out.put("license", &self.license)?;
        out.put("max_tasks_max", &self.max_tasks_max)?;
        out.put("plugin_version", &self.plugin_version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StreamConnectorKindResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StreamConnectorKindResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
