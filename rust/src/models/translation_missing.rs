// this file is @generated

/// A locale key a declared language lacks, or a Term that does not say a declared language.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct TranslationMissing {
    /// The locale key; absent for a Term.
    pub key: Option<String>,

    pub language: String,

    /// The Screens whose renders show the key's text, when known.
    pub screens: Vec<String>,

    /// The Term id; absent for a locale key.
    pub term: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TranslationMissing {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(language: impl Into<String>, screens: Vec<String>) -> Self {
        Self {
            key: None,
            language: language.into(),
            screens,
            term: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for TranslationMissing {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("key")?;
        let field_1 = fields.required("language")?;
        let field_2 = fields.required("screens")?;
        let field_3 = fields.optional("term")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            language: field_1,
            screens: field_2,
            term: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TranslationMissing {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "key", &self.key)?;
        out.put("language", &self.language)?;
        out.put("screens", &self.screens)?;
        crate::models::codec::put_some(out, "term", &self.term)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TranslationMissing {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TranslationMissing {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
