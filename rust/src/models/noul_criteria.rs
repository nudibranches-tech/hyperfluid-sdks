// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct NoulCriteria {
    /// What counts as no.
    pub r#false: Option<serde_json::Value>,

    /// What counts as yes.
    pub r#true: Option<serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NoulCriteria {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            r#false: None,
            r#true: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `false`.
    #[must_use]
    pub fn r#false(mut self, r#false: impl Into<serde_json::Value>) -> Self {
        self.r#false = Some(r#false.into());
        self
    }

    /// Sets `true`.
    #[must_use]
    pub fn r#true(mut self, r#true: impl Into<serde_json::Value>) -> Self {
        self.r#true = Some(r#true.into());
        self
    }
}

impl crate::models::codec::Decode for NoulCriteria {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("false")?;
        let field_1 = fields.optional("true")?;
        let rest = fields.rest()?;
        Ok(Self {
            r#false: field_0,
            r#true: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NoulCriteria {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "false", &self.r#false)?;
        crate::models::codec::put_some(out, "true", &self.r#true)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NoulCriteria {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NoulCriteria {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
