// this file is @generated

/// The resume messages the session's agent has read the decisions of.
#[derive(Clone, Debug, PartialEq)]
pub struct AcknowledgeCodeAccessAsksRequest {
    /// `resume_id`s of the asks whose decisions the agent read itself.
    pub resume_ids: Vec<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AcknowledgeCodeAccessAsksRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(resume_ids: Vec<uuid::Uuid>) -> Self {
        Self {
            resume_ids,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AcknowledgeCodeAccessAsksRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("resume_ids")?;
        let rest = fields.rest()?;
        Ok(Self {
            resume_ids: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AcknowledgeCodeAccessAsksRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("resume_ids", &self.resume_ids)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AcknowledgeCodeAccessAsksRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AcknowledgeCodeAccessAsksRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
