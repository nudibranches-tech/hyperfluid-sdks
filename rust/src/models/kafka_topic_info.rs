// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaTopicInfo {
    pub cleanup_policy: Option<String>,

    pub name: String,

    pub partitions: i32,

    pub replication_factor: i32,

    pub retention_ms: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaTopicInfo {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>, partitions: i32, replication_factor: i32) -> Self {
        Self {
            cleanup_policy: None,
            name: name.into(),
            partitions,
            replication_factor,
            retention_ms: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaTopicInfo {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("cleanup_policy")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("partitions")?;
        let field_3 = fields.required("replication_factor")?;
        let field_4 = fields.optional("retention_ms")?;
        let rest = fields.rest()?;
        Ok(Self {
            cleanup_policy: field_0,
            name: field_1,
            partitions: field_2,
            replication_factor: field_3,
            retention_ms: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaTopicInfo {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "cleanup_policy", &self.cleanup_policy)?;
        out.put("name", &self.name)?;
        out.put("partitions", &self.partitions)?;
        out.put("replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(out, "retention_ms", &self.retention_ms)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaTopicInfo {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaTopicInfo {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
