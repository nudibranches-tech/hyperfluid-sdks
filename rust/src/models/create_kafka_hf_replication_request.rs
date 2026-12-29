// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateKafkaHfReplicationRequest {
    /// The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none.
    pub groups_pattern: Option<Option<String>>,

    /// A DNS label of at most 63 characters, unique in the environment.
    pub name: String,

    /// 1 to 10. Absent: the target's effective replication factor.
    pub replication_factor: Option<Option<i32>>,

    /// The cluster to replicate from: of the same organization, in this environment or
    /// another (then the caller needs `kafka_hf_topic:read_messages` and
    /// `kafka_hf_access:create` on it). In `grants` authorization mode.
    pub source_kafka_service_id: uuid::Uuid,

    /// Absent: true.
    pub sync_group_offsets: Option<Option<bool>>,

    /// The cluster to replicate into: in this environment, in `grants` authorization mode.
    pub target_kafka_service_id: uuid::Uuid,

    /// A regular expression of topics to leave out; the platform's internal topics are always
    /// left out.
    pub topics_exclude_pattern: Option<Option<String>>,

    /// `|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally
    /// followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`.
    pub topics_pattern: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfReplicationRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        name: impl Into<String>,
        source_kafka_service_id: uuid::Uuid,
        target_kafka_service_id: uuid::Uuid,
        topics_pattern: impl Into<String>,
    ) -> Self {
        Self {
            groups_pattern: None,
            name: name.into(),
            replication_factor: None,
            source_kafka_service_id,
            sync_group_offsets: None,
            target_kafka_service_id,
            topics_exclude_pattern: None,
            topics_pattern: topics_pattern.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `groups_pattern`.
    #[must_use]
    pub fn groups_pattern(mut self, groups_pattern: impl Into<String>) -> Self {
        self.groups_pattern = Some(Some(groups_pattern.into()));
        self
    }

    /// Sends `groups_pattern` as `null`, clearing it.
    #[must_use]
    pub fn clear_groups_pattern(mut self) -> Self {
        self.groups_pattern = Some(None);
        self
    }

    /// Sets `replication_factor`.
    #[must_use]
    pub fn replication_factor(mut self, replication_factor: impl Into<i32>) -> Self {
        self.replication_factor = Some(Some(replication_factor.into()));
        self
    }

    /// Sends `replication_factor` as `null`, clearing it.
    #[must_use]
    pub fn clear_replication_factor(mut self) -> Self {
        self.replication_factor = Some(None);
        self
    }

    /// Sets `sync_group_offsets`.
    #[must_use]
    pub fn sync_group_offsets(mut self, sync_group_offsets: impl Into<bool>) -> Self {
        self.sync_group_offsets = Some(Some(sync_group_offsets.into()));
        self
    }

    /// Sends `sync_group_offsets` as `null`, clearing it.
    #[must_use]
    pub fn clear_sync_group_offsets(mut self) -> Self {
        self.sync_group_offsets = Some(None);
        self
    }

    /// Sets `topics_exclude_pattern`.
    #[must_use]
    pub fn topics_exclude_pattern(mut self, topics_exclude_pattern: impl Into<String>) -> Self {
        self.topics_exclude_pattern = Some(Some(topics_exclude_pattern.into()));
        self
    }

    /// Sends `topics_exclude_pattern` as `null`, clearing it.
    #[must_use]
    pub fn clear_topics_exclude_pattern(mut self) -> Self {
        self.topics_exclude_pattern = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateKafkaHfReplicationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("groups_pattern")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.nullable("replication_factor")?;
        let field_3 = fields.required("source_kafka_service_id")?;
        let field_4 = fields.nullable("sync_group_offsets")?;
        let field_5 = fields.required("target_kafka_service_id")?;
        let field_6 = fields.nullable("topics_exclude_pattern")?;
        let field_7 = fields.required("topics_pattern")?;
        let rest = fields.rest()?;
        Ok(Self {
            groups_pattern: field_0,
            name: field_1,
            replication_factor: field_2,
            source_kafka_service_id: field_3,
            sync_group_offsets: field_4,
            target_kafka_service_id: field_5,
            topics_exclude_pattern: field_6,
            topics_pattern: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateKafkaHfReplicationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "groups_pattern", &self.groups_pattern)?;
        out.put("name", &self.name)?;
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
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateKafkaHfReplicationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateKafkaHfReplicationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
