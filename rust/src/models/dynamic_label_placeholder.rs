// this file is @generated

/// Placeholder definition for dynamic labels.
/// Used to extract variable parts from documents (dates, names, etc.)
#[derive(Clone, Debug, PartialEq)]
pub struct DynamicLabelPlaceholder {
    /// Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")
    pub format: String,

    /// Unique identifier for this placeholder (e.g., "year", "employee_name")
    pub id: String,

    /// Validation rules for the extracted value
    pub rules: Option<Vec<String>>,

    /// Instructions for the LLM on how to extract this value from the document
    pub source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DynamicLabelPlaceholder {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        format: impl Into<String>,
        id: impl Into<String>,
        source: impl Into<String>,
    ) -> Self {
        Self {
            format: format.into(),
            id: id.into(),
            rules: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `rules`.
    #[must_use]
    pub fn rules(mut self, rules: impl Into<Vec<String>>) -> Self {
        self.rules = Some(rules.into());
        self
    }
}

impl crate::models::codec::Decode for DynamicLabelPlaceholder {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("format")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("rules")?;
        let field_3 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            format: field_0,
            id: field_1,
            rules: field_2,
            source: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DynamicLabelPlaceholder {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("format", &self.format)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "rules", &self.rules)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DynamicLabelPlaceholder {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DynamicLabelPlaceholder {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
