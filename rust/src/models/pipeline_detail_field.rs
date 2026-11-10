// this file is @generated
use super::pipeline_field_reference::PipelineFieldReference;

/// A single labeled field shown on a connector detail page.
/// Sensitive fields are masked in the UI; copyable fields show a copy button.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PipelineDetailField {
    pub copyable: bool,

    pub label: String,

    pub reference: Option<PipelineFieldReference>,

    pub sensitive: bool,

    pub value: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineDetailField {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        copyable: bool,
        label: impl Into<String>,
        sensitive: bool,
        value: impl Into<String>,
    ) -> Self {
        Self {
            copyable,
            label: label.into(),
            reference: None,
            sensitive,
            value: value.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PipelineDetailField {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("copyable")?;
        let field_1 = fields.required("label")?;
        let field_2 = fields.optional("reference")?;
        let field_3 = fields.required("sensitive")?;
        let field_4 = fields.required("value")?;
        let rest = fields.rest()?;
        Ok(Self {
            copyable: field_0,
            label: field_1,
            reference: field_2,
            sensitive: field_3,
            value: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PipelineDetailField {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("copyable", &self.copyable)?;
        out.put("label", &self.label)?;
        crate::models::codec::put_some(out, "reference", &self.reference)?;
        out.put("sensitive", &self.sensitive)?;
        out.put("value", &self.value)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PipelineDetailField {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PipelineDetailField {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
