// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct FakerTableFieldOptions {
    pub blank: Option<f32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl FakerTableFieldOptions {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            blank: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `blank`.
    #[must_use]
    pub fn blank(mut self, blank: impl Into<f32>) -> Self {
        self.blank = Some(blank.into());
        self
    }
}

impl crate::models::codec::Decode for FakerTableFieldOptions {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("blank")?;
        let rest = fields.rest()?;
        Ok(Self {
            blank: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for FakerTableFieldOptions {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "blank", &self.blank)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for FakerTableFieldOptions {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for FakerTableFieldOptions {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
