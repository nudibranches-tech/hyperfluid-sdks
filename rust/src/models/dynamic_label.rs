// this file is @generated
use super::dynamic_label_placeholder::DynamicLabelPlaceholder;

/// Dynamic label configuration with format string and placeholders.
/// The format string contains placeholders like {year}, {date}, {name} that
/// get replaced with extracted values.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DynamicLabel {
    /// Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
    pub format: String,

    /// Placeholders to extract from the document
    pub placeholders: Vec<DynamicLabelPlaceholder>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DynamicLabel {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<String>, placeholders: Vec<DynamicLabelPlaceholder>) -> Self {
        Self {
            format: format.into(),
            placeholders,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DynamicLabel {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("format")?;
        let field_1 = fields.required("placeholders")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            placeholders: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DynamicLabel {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("format", &self.format)?;
        out.put("placeholders", &self.placeholders)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DynamicLabel {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DynamicLabel {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
