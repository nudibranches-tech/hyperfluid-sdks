// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct UpdateKafkaHfTopicRequest {
    /// Whole-map replace when present (not a deep merge).
    pub config: Option<Option<std::collections::HashMap<String, String>>>,

    pub partitions: Option<Option<i32>>,

    /// Distinguish "field absent" (`None` = keep current value) from "field
    /// set to JSON `null`" (`Some(None)` = clear the override, reverting to
    /// inheriting the service's replication factor) — mirrors
    /// `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option.
    pub replicas: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateKafkaHfTopicRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            config: None,
            partitions: None,
            replicas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.config = Some(Some(config.into()));
        self
    }

    /// Sends `config` as `null`, clearing it.
    #[must_use]
    pub fn clear_config(mut self) -> Self {
        self.config = Some(None);
        self
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<i32>) -> Self {
        self.partitions = Some(Some(partitions.into()));
        self
    }

    /// Sends `partitions` as `null`, clearing it.
    #[must_use]
    pub fn clear_partitions(mut self) -> Self {
        self.partitions = Some(None);
        self
    }

    /// Sets `replicas`.
    #[must_use]
    pub fn replicas(mut self, replicas: impl Into<i32>) -> Self {
        self.replicas = Some(Some(replicas.into()));
        self
    }

    /// Sends `replicas` as `null`, clearing it.
    #[must_use]
    pub fn clear_replicas(mut self) -> Self {
        self.replicas = Some(None);
        self
    }
}

impl crate::models::codec::Decode for UpdateKafkaHfTopicRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("config")?;
        let field_1 = fields.nullable("partitions")?;
        let field_2 = fields.nullable("replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            partitions: field_1,
            replicas: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateKafkaHfTopicRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        crate::models::codec::put_some(out, "partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateKafkaHfTopicRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateKafkaHfTopicRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
