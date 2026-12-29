// this file is @generated
use super::{
    kafka_hf_replication_phase::KafkaHfReplicationPhase,
    replication_connector_response::ReplicationConnectorResponse,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfReplicationResponse {
    /// The MirrorMaker 2 connectors and their tasks, as the platform last reported them.
    pub connectors: Vec<ReplicationConnectorResponse>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub groups_pattern: Option<String>,

    /// The environment of the target cluster, where the replication lives.
    pub harbor_id: uuid::Uuid,

    pub id: uuid::Uuid,

    pub message: Option<String>,

    pub name: String,

    pub phase: KafkaHfReplicationPhase,

    /// As set; absent means the target's effective replication factor.
    pub replication_factor: Option<i32>,

    pub source_kafka_service_id: uuid::Uuid,

    /// As set; absent means the group offsets are synchronized.
    pub sync_group_offsets: Option<bool>,

    pub target_kafka_service_id: uuid::Uuid,

    pub topics_exclude_pattern: Option<String>,

    pub topics_pattern: String,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfReplicationResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connectors: Vec<ReplicationConnectorResponse>,
        created_at: chrono::DateTime<chrono::Utc>,
        harbor_id: uuid::Uuid,
        id: uuid::Uuid,
        name: impl Into<String>,
        phase: impl Into<KafkaHfReplicationPhase>,
        source_kafka_service_id: uuid::Uuid,
        target_kafka_service_id: uuid::Uuid,
        topics_pattern: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            connectors,
            created_at,
            groups_pattern: None,
            harbor_id,
            id,
            message: None,
            name: name.into(),
            phase: phase.into(),
            replication_factor: None,
            source_kafka_service_id,
            sync_group_offsets: None,
            target_kafka_service_id,
            topics_exclude_pattern: None,
            topics_pattern: topics_pattern.into(),
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfReplicationResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connectors")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.optional("groups_pattern")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("id")?;
        let field_5 = fields.optional("message")?;
        let field_6 = fields.required("name")?;
        let field_7 = fields.required("phase")?;
        let field_8 = fields.optional("replication_factor")?;
        let field_9 = fields.required("source_kafka_service_id")?;
        let field_10 = fields.optional("sync_group_offsets")?;
        let field_11 = fields.required("target_kafka_service_id")?;
        let field_12 = fields.optional("topics_exclude_pattern")?;
        let field_13 = fields.required("topics_pattern")?;
        let field_14 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            connectors: field_0,
            created_at: field_1,
            groups_pattern: field_2,
            harbor_id: field_3,
            id: field_4,
            message: field_5,
            name: field_6,
            phase: field_7,
            replication_factor: field_8,
            source_kafka_service_id: field_9,
            sync_group_offsets: field_10,
            target_kafka_service_id: field_11,
            topics_exclude_pattern: field_12,
            topics_pattern: field_13,
            updated_at: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfReplicationResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connectors", &self.connectors)?;
        out.put("created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "groups_pattern", &self.groups_pattern)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "replication_factor", &self.replication_factor)?;
        out.put("source_kafka_service_id", &self.source_kafka_service_id)?;
        crate::models::codec::put_some(out, "sync_group_offsets", &self.sync_group_offsets)?;
        out.put("target_kafka_service_id", &self.target_kafka_service_id)?;
        crate::models::codec::put_some(
            out,
            "topics_exclude_pattern",
            &self.topics_exclude_pattern,
        )?;
        out.put("topics_pattern", &self.topics_pattern)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfReplicationResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfReplicationResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
