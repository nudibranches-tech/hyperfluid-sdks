// this file is @generated

/// The choice the person picks on a question of the Builder's.
#[derive(Clone, Debug, PartialEq)]
pub struct ChooseRequest {
    /// The choice, 0-based, as the question lists them.
    pub choice: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChooseRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(choice: i32) -> Self {
        Self {
            choice,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChooseRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("choice")?;
        let rest = fields.rest()?;
        Ok(Self {
            choice: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChooseRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("choice", &self.choice)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChooseRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChooseRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
