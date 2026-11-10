// this file is @generated

/// Open Data connector source configuration
#[derive(Clone, Debug, PartialEq)]
pub struct OpenDataSourceConfig {
    /// Dataset identifier from the open data catalog (e.g., "rnic")
    pub dataset_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OpenDataSourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(dataset_id: impl Into<String>) -> Self {
        Self {
            dataset_id: dataset_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OpenDataSourceConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("dataset_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            dataset_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OpenDataSourceConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("dataset_id", &self.dataset_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OpenDataSourceConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OpenDataSourceConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
