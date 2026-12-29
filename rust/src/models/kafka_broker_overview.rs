// this file is @generated
use super::{
    kafka_broker_node::KafkaBrokerNode, kafka_broker_reachability::KafkaBrokerReachability,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaBrokerOverview {
    pub brokers: Vec<KafkaBrokerNode>,

    pub cluster_id: Option<String>,

    pub controller_id: Option<i32>,

    pub partition_count: i64,

    pub reachability: KafkaBrokerReachability,

    /// From the broker, or from the console's records when it cannot be reached.
    pub topic_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaBrokerOverview {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        brokers: Vec<KafkaBrokerNode>,
        partition_count: i64,
        reachability: impl Into<KafkaBrokerReachability>,
        topic_count: i64,
    ) -> Self {
        Self {
            brokers,
            cluster_id: None,
            controller_id: None,
            partition_count,
            reachability: reachability.into(),
            topic_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaBrokerOverview {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("brokers")?;
        let field_1 = fields.optional("cluster_id")?;
        let field_2 = fields.optional("controller_id")?;
        let field_3 = fields.required("partition_count")?;
        let field_4 = fields.required("reachability")?;
        let field_5 = fields.required("topic_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            brokers: field_0,
            cluster_id: field_1,
            controller_id: field_2,
            partition_count: field_3,
            reachability: field_4,
            topic_count: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaBrokerOverview {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("brokers", &self.brokers)?;
        crate::models::codec::put_some(out, "cluster_id", &self.cluster_id)?;
        crate::models::codec::put_some(out, "controller_id", &self.controller_id)?;
        out.put("partition_count", &self.partition_count)?;
        out.put("reachability", &self.reachability)?;
        out.put("topic_count", &self.topic_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaBrokerOverview {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaBrokerOverview {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
