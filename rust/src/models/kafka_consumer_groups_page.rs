// this file is @generated
use super::{
    kafka_consumer_group_summary::KafkaConsumerGroupSummary,
    kafka_groups_reachability::KafkaGroupsReachability,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaConsumerGroupsPage {
    pub data: Vec<KafkaConsumerGroupSummary>,

    pub limit: i64,

    pub page: i64,

    pub reachability: KafkaGroupsReachability,

    pub total: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaConsumerGroupsPage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        data: Vec<KafkaConsumerGroupSummary>,
        limit: i64,
        page: i64,
        reachability: impl Into<KafkaGroupsReachability>,
        total: i64,
    ) -> Self {
        Self {
            data,
            limit,
            page,
            reachability: reachability.into(),
            total,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaConsumerGroupsPage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("data")?;
        let field_1 = fields.required("limit")?;
        let field_2 = fields.required("page")?;
        let field_3 = fields.required("reachability")?;
        let field_4 = fields.required("total")?;
        let rest = fields.rest()?;
        Ok(Self {
            data: field_0,
            limit: field_1,
            page: field_2,
            reachability: field_3,
            total: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaConsumerGroupsPage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("data", &self.data)?;
        out.put("limit", &self.limit)?;
        out.put("page", &self.page)?;
        out.put("reachability", &self.reachability)?;
        out.put("total", &self.total)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaConsumerGroupsPage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaConsumerGroupsPage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
