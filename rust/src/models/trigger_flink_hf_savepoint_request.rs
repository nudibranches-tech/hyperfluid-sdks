// this file is @generated
use super::flink_savepoint_format_dto::FlinkSavepointFormatDto;

#[derive(Clone, Debug, Default, PartialEq)]
pub struct TriggerFlinkHfSavepointRequest {
    pub format: Option<Option<FlinkSavepointFormatDto>>,

    /// A label for the savepoint, at most 63 characters.
    pub name: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TriggerFlinkHfSavepointRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            format: None,
            name: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `format`.
    #[must_use]
    pub fn format(mut self, format: impl Into<FlinkSavepointFormatDto>) -> Self {
        self.format = Some(Some(format.into()));
        self
    }

    /// Sends `format` as `null`, clearing it.
    #[must_use]
    pub fn clear_format(mut self) -> Self {
        self.format = Some(None);
        self
    }

    /// Sets `name`.
    #[must_use]
    pub fn name(mut self, name: impl Into<String>) -> Self {
        self.name = Some(Some(name.into()));
        self
    }

    /// Sends `name` as `null`, clearing it.
    #[must_use]
    pub fn clear_name(mut self) -> Self {
        self.name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for TriggerFlinkHfSavepointRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("format")?;
        let field_1 = fields.nullable("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TriggerFlinkHfSavepointRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "format", &self.format)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TriggerFlinkHfSavepointRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TriggerFlinkHfSavepointRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
