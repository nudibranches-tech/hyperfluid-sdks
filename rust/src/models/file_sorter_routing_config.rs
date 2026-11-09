// this file is @generated

/// FileSorter routing configuration
#[derive(Clone, Debug, Default, PartialEq)]
pub struct FileSorterRoutingConfig {
    /// Default category if no label matches
    pub default_category: Option<String>,

    /// Regex to extract prefix from source path (single capture group)
    pub source_prefix_regex: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FileSorterRoutingConfig {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_category: None,
            source_prefix_regex: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_category`.
    #[must_use]
    pub fn default_category(mut self, default_category: impl Into<String>) -> Self {
        self.default_category = Some(default_category.into());
        self
    }

    /// Sets `source_prefix_regex`.
    #[must_use]
    pub fn source_prefix_regex(mut self, source_prefix_regex: impl Into<String>) -> Self {
        self.source_prefix_regex = Some(source_prefix_regex.into());
        self
    }
}

impl crate::models::codec::Decode for FileSorterRoutingConfig {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("default_category")?;
        let field_1 = fields.optional("source_prefix_regex")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_category: field_0,
            source_prefix_regex: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FileSorterRoutingConfig {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_category", &self.default_category)?;
        crate::models::codec::put_some(out, "source_prefix_regex", &self.source_prefix_regex)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FileSorterRoutingConfig {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FileSorterRoutingConfig {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
