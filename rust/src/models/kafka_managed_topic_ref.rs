// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaManagedTopicRef {
    pub phase: String,

    pub topic_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaManagedTopicRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(phase: impl Into<String>, topic_id: uuid::Uuid) -> Self {
        Self {
            phase: phase.into(),
            topic_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaManagedTopicRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("phase")?;
        let field_1 = fields.required("topic_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            phase: field_0,
            topic_id: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaManagedTopicRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("phase", &self.phase)?;
        out.put("topic_id", &self.topic_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaManagedTopicRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaManagedTopicRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
