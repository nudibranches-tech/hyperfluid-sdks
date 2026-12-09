// this file is @generated

/// One field a save changed: `model`, from `claude-sonnet-4-5` to `claude-sonnet-5-5`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SettingsChange {
    /// A key of [`rule`].
    pub field: String,

    pub from: Option<String>,

    pub to: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SettingsChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(field: impl Into<String>) -> Self {
        Self {
            field: field.into(),
            from: None,
            to: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SettingsChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("field")?;
        let field_1 = fields.optional("from")?;
        let field_2 = fields.optional("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            field: field_0,
            from: field_1,
            to: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SettingsChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("field", &self.field)?;
        crate::models::codec::put_some(out, "from", &self.from)?;
        crate::models::codec::put_some(out, "to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SettingsChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SettingsChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
