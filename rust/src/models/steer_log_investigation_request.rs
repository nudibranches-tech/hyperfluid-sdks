// this file is @generated

/// A message to the agent while it works.
#[derive(Clone, Debug, PartialEq)]
pub struct SteerLogInvestigationRequest {
    /// 1 to 1000 characters; at most 10 per turn.
    pub message: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SteerLogInvestigationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(message: impl Into<String>) -> Self {
        Self {
            message: message.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SteerLogInvestigationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("message")?;
        let rest = fields.rest()?;
        Ok(Self {
            message: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SteerLogInvestigationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("message", &self.message)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SteerLogInvestigationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SteerLogInvestigationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
