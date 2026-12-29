// this file is @generated
use super::kafka_consumer_group_assignment::KafkaConsumerGroupAssignment;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupMember {
    pub assignments: Vec<KafkaConsumerGroupAssignment>,

    pub client_id: String,

    pub host: String,

    pub member_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupMember {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        assignments: Vec<KafkaConsumerGroupAssignment>,
        client_id: impl Into<String>,
        host: impl Into<String>,
        member_id: impl Into<String>,
    ) -> Self {
        Self {
            assignments,
            client_id: client_id.into(),
            host: host.into(),
            member_id: member_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupMember {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("assignments")?;
        let field_1 = fields.required("client_id")?;
        let field_2 = fields.required("host")?;
        let field_3 = fields.required("member_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            assignments: field_0,
            client_id: field_1,
            host: field_2,
            member_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupMember {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("assignments", &self.assignments)?;
        out.put("client_id", &self.client_id)?;
        out.put("host", &self.host)?;
        out.put("member_id", &self.member_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupMember {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupMember {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
