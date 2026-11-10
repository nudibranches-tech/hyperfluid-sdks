// this file is @generated
use super::dynamic_label_placeholder::DynamicLabelPlaceholder;

/// Dynamic label - category path with extracted placeholders
#[derive(Clone, Debug, PartialEq)]
pub struct LabelTypeDynamicVariant {
    /// Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
    pub format: String,

    /// Placeholders to extract from the document
    pub placeholders: Vec<DynamicLabelPlaceholder>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl LabelTypeDynamicVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(format: impl Into<String>, placeholders: Vec<DynamicLabelPlaceholder>) -> Self {
        Self {
            format: format.into(),
            placeholders,
            r#type: "dynamic".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for LabelTypeDynamicVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("format")?;
        let field_1 = fields.required("placeholders")?;
        let field_2 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            placeholders: field_1,
            r#type: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for LabelTypeDynamicVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("format", &self.format)?;
        out.put("placeholders", &self.placeholders)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for LabelTypeDynamicVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for LabelTypeDynamicVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
