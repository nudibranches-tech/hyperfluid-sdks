// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct PasswordPolicySpec {
    pub min_length: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PasswordPolicySpec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            min_length: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `min_length`.
    #[must_use]
    pub fn min_length(mut self, min_length: impl Into<i32>) -> Self {
        self.min_length = Some(min_length.into());
        self
    }
}

impl crate::models::codec::Decode for PasswordPolicySpec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("minLength")?;
        let rest = fields.rest()?;
        Ok(Self {
            min_length: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PasswordPolicySpec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "minLength", &self.min_length)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PasswordPolicySpec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PasswordPolicySpec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
