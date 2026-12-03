// this file is @generated

/// One choice of "How do you plan to use the trial?". Stored, offered publicly
/// and read by the cockpit in this one shape.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SignupIntendedUseOption {
    /// Stored on the request as `intended_use`; stable across renames.
    pub key: String,

    /// 1 to 60 characters.
    pub label: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SignupIntendedUseOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, label: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            label: label.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SignupIntendedUseOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("label")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            label: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SignupIntendedUseOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("label", &self.label)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SignupIntendedUseOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SignupIntendedUseOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
