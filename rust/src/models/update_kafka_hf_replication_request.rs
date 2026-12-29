// this file is @generated

/// A field absent keeps its value; `null` clears an optional one. The source, the target and
/// the name cannot change.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfReplicationRequest {
    pub groups_pattern: Option<Option<String>>,

    pub replication_factor: Option<Option<i32>>,

    pub sync_group_offsets: Option<Option<bool>>,

    pub topics_exclude_pattern: Option<Option<String>>,

    pub topics_pattern: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfReplicationRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            groups_pattern: None,
            replication_factor: None,
            sync_group_offsets: None,
            topics_exclude_pattern: None,
            topics_pattern: None,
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

    /// Sets `topics_pattern`.
    #[must_use]
    pub fn topics_pattern(mut self, topics_pattern: impl Into<String>) -> Self {
        self.topics_pattern = Some(Some(topics_pattern.into()));
        self
    }

    /// Sends `topics_pattern` as `null`, clearing it.
    #[must_use]
    pub fn clear_topics_pattern(mut self) -> Self {
        self.topics_pattern = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateKafkaHfReplicationRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("groups_pattern")?;
        let field_1 = fields.nullable("replication_factor")?;
        let field_2 = fields.nullable("sync_group_offsets")?;
        let field_3 = fields.nullable("topics_exclude_pattern")?;
        let field_4 = fields.nullable("topics_pattern")?;
        let rest = fields.rest()?;
        Ok(Self {
            groups_pattern: field_0,
            replication_factor: field_1,
            sync_group_offsets: field_2,
            topics_exclude_pattern: field_3,
            topics_pattern: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfReplicationRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "groups_pattern", &self.groups_pattern)?;
        crate::models::codec::put_some(out, "replication_factor", &self.replication_factor)?;
        crate::models::codec::put_some(out, "sync_group_offsets", &self.sync_group_offsets)?;
        crate::models::codec::put_some(
            out,
            "topics_exclude_pattern",
            &self.topics_exclude_pattern,
        )?;
        crate::models::codec::put_some(out, "topics_pattern", &self.topics_pattern)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateKafkaHfReplicationRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateKafkaHfReplicationRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
