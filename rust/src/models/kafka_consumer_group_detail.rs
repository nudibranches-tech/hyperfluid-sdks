// this file is @generated
use super::{
    kafka_consumer_group_member::KafkaConsumerGroupMember,
    kafka_consumer_group_offset::KafkaConsumerGroupOffset,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupDetail {
    pub group_id: String,

    pub members: Vec<KafkaConsumerGroupMember>,

    pub offsets: Vec<KafkaConsumerGroupOffset>,

    pub protocol: String,

    pub state: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupDetail {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        group_id: impl Into<String>,
        members: Vec<KafkaConsumerGroupMember>,
        offsets: Vec<KafkaConsumerGroupOffset>,
        protocol: impl Into<String>,
        state: impl Into<String>,
    ) -> Self {
        Self {
            group_id: group_id.into(),
            members,
            offsets,
            protocol: protocol.into(),
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupDetail {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("group_id")?;
        let field_1 = fields.required("members")?;
        let field_2 = fields.required("offsets")?;
        let field_3 = fields.required("protocol")?;
        let field_4 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_id: field_0,
            members: field_1,
            offsets: field_2,
            protocol: field_3,
            state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupDetail {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("group_id", &self.group_id)?;
        out.put("members", &self.members)?;
        out.put("offsets", &self.offsets)?;
        out.put("protocol", &self.protocol)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupDetail {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupDetail {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
