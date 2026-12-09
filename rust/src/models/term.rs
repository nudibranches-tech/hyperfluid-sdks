// this file is @generated

/// A word of the product (`v<n>`, shown V-n): what it means and how each language says it.
#[derive(Clone, Debug, PartialEq)]
pub struct Term {
    pub entity: Option<String>,

    pub id: String,

    pub means: Option<String>,

    /// Words never to use for it.
    pub never: Option<Vec<String>>,

    /// The word per language code (`en: Batch`, `fr: Lot`).
    pub say: Option<std::collections::HashMap<String, String>>,

    pub term: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Term {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(id: impl Into<String>, term: impl Into<String>) -> Self {
        Self {
            entity: None,
            id: id.into(),
            means: None,
            never: None,
            say: None,
            term: term.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `entity`.
    #[must_use]
    pub fn entity(mut self, entity: impl Into<String>) -> Self {
        self.entity = Some(entity.into());
        self
    }

    /// Sets `means`.
    #[must_use]
    pub fn means(mut self, means: impl Into<String>) -> Self {
        self.means = Some(means.into());
        self
    }

    /// Sets `never`.
    #[must_use]
    pub fn never(mut self, never: impl Into<Vec<String>>) -> Self {
        self.never = Some(never.into());
        self
    }

    /// Sets `say`.
    #[must_use]
    pub fn say(mut self, say: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.say = Some(say.into());
        self
    }
}

impl crate::models::codec::Decode for Term {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("entity")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("means")?;
        let field_3 = fields.optional("never")?;
        let field_4 = fields.optional("say")?;
        let field_5 = fields.required("term")?;
        let rest = fields.rest()?;
        Ok(Self {
            entity: field_0,
            id: field_1,
            means: field_2,
            never: field_3,
            say: field_4,
            term: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Term {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "entity", &self.entity)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "means", &self.means)?;
        crate::models::codec::put_some(out, "never", &self.never)?;
        crate::models::codec::put_some(out, "say", &self.say)?;
        out.put("term", &self.term)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Term {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Term {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
