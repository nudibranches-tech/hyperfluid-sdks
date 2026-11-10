// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaHfTopicResponse {
    pub config: std::collections::HashMap<String, String>,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub kafka_service_id: uuid::Uuid,

    pub message: Option<String>,

    pub name: String,

    pub observed_partitions: Option<i32>,

    pub observed_replicas: Option<i32>,

    pub partitions: i32,

    pub replicas: Option<i32>,

    pub status: String,

    pub topic_id: Option<String>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaHfTopicResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        config: std::collections::HashMap<String, String>,
        created_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kafka_service_id: uuid::Uuid,
        name: impl Into<String>,
        partitions: i32,
        status: impl Into<String>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            config,
            created_at,
            id,
            kafka_service_id,
            message: None,
            name: name.into(),
            observed_partitions: None,
            observed_replicas: None,
            partitions,
            replicas: None,
            status: status.into(),
            topic_id: None,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaHfTopicResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("config")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("kafka_service_id")?;
        let field_4 = fields.optional("message")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("observed_partitions")?;
        let field_7 = fields.optional("observed_replicas")?;
        let field_8 = fields.required("partitions")?;
        let field_9 = fields.optional("replicas")?;
        let field_10 = fields.required("status")?;
        let field_11 = fields.optional("topic_id")?;
        let field_12 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            created_at: field_1,
            id: field_2,
            kafka_service_id: field_3,
            message: field_4,
            name: field_5,
            observed_partitions: field_6,
            observed_replicas: field_7,
            partitions: field_8,
            replicas: field_9,
            status: field_10,
            topic_id: field_11,
            updated_at: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaHfTopicResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("config", &self.config)?;
        out.put("created_at", &self.created_at)?;
        out.put("id", &self.id)?;
        out.put("kafka_service_id", &self.kafka_service_id)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "observed_partitions", &self.observed_partitions)?;
        crate::models::codec::put_some(out, "observed_replicas", &self.observed_replicas)?;
        out.put("partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        out.put("status", &self.status)?;
        crate::models::codec::put_some(out, "topic_id", &self.topic_id)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaHfTopicResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaHfTopicResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
