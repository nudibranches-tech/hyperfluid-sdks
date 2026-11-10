// this file is @generated
use super::import_api_extra_filter::ImportApiExtraFilter;

/// Copy pipeline source configuration (Import API)
#[derive(Clone, Debug, PartialEq)]
pub struct CopySourceConfig {
    pub extra_filter: Option<ImportApiExtraFilter>,

    /// Import API Key for authentication
    pub import_api_key: String,

    /// Import API URL (source endpoint)
    pub import_api_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CopySourceConfig {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(import_api_key: impl Into<String>, import_api_url: impl Into<String>) -> Self {
        Self {
            extra_filter: None,
            import_api_key: import_api_key.into(),
            import_api_url: import_api_url.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `extra_filter`.
    #[must_use]
    pub fn extra_filter(mut self, extra_filter: impl Into<ImportApiExtraFilter>) -> Self {
        self.extra_filter = Some(extra_filter.into());
        self
    }
}

impl crate::models::codec::Decode for CopySourceConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("extra_filter")?;
        let field_1 = fields.required("import_api_key")?;
        let field_2 = fields.required("import_api_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            extra_filter: field_0,
            import_api_key: field_1,
            import_api_url: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CopySourceConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "extra_filter", &self.extra_filter)?;
        out.put("import_api_key", &self.import_api_key)?;
        out.put("import_api_url", &self.import_api_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CopySourceConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CopySourceConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
