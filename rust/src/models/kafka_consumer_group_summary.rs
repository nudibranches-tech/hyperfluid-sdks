// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupSummary {
    pub group_id: String,

    pub members: i32,

    pub state: String,

    /// The topics the members are assigned.
    pub topics: Vec<String>,

    /// The sum of the lag of the partitions the group has committed, over the topics it is
    /// assigned or has committed on. Absent when it has committed none.
    pub total_lag: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        group_id: impl Into<String>,
        members: i32,
        state: impl Into<String>,
        topics: Vec<String>,
    ) -> Self {
        Self {
            group_id: group_id.into(),
            members,
            state: state.into(),
            topics,
            total_lag: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("group_id")?;
        let field_1 = fields.required("members")?;
        let field_2 = fields.required("state")?;
        let field_3 = fields.required("topics")?;
        let field_4 = fields.optional("total_lag")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_id: field_0,
            members: field_1,
            state: field_2,
            topics: field_3,
            total_lag: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("group_id", &self.group_id)?;
        out.put("members", &self.members)?;
        out.put("state", &self.state)?;
        out.put("topics", &self.topics)?;
        crate::models::codec::put_some(out, "total_lag", &self.total_lag)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
