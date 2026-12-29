// this file is @generated
use super::{kafka_managed_topic_ref::KafkaManagedTopicRef, kafka_topic_drift::KafkaTopicDrift};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaLiveTopic {
    pub drift: KafkaTopicDrift,

    pub internal: bool,

    pub managed: Option<KafkaManagedTopicRef>,

    pub name: String,

    pub partitions: i32,

    pub replication_factor: i32,

    pub size_bytes: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaLiveTopic {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        drift: impl Into<KafkaTopicDrift>,
        internal: bool,
        name: impl Into<String>,
        partitions: i32,
        replication_factor: i32,
    ) -> Self {
        Self {
            drift: drift.into(),
            internal,
            managed: None,
            name: name.into(),
            partitions,
            replication_factor,
            size_bytes: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaLiveTopic {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("drift")?;
        let field_1 = fields.required("internal")?;
        let field_2 = fields.optional("managed")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("partitions")?;
        let field_5 = fields.required("replication_factor")?;
        let field_6 = fields.optional("size_bytes")?;
        let rest = fields.rest()?;
        Ok(Self {
            drift: field_0,
            internal: field_1,
            managed: field_2,
            name: field_3,
            partitions: field_4,
            replication_factor: field_5,
            size_bytes: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaLiveTopic {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("drift", &self.drift)?;
        out.put("internal", &self.internal)?;
        crate::models::codec::put_some(out, "managed", &self.managed)?;
        out.put("name", &self.name)?;
        out.put("partitions", &self.partitions)?;
        out.put("replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(out, "size_bytes", &self.size_bytes)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaLiveTopic {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaLiveTopic {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
