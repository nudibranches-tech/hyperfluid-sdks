// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct CreateKafkaHfTopicRequest {
    pub config: Option<std::collections::HashMap<String, String>>,

    pub name: String,

    pub partitions: Option<i32>,

    /// `None` = inherit the owning KafkaHFService's `replication_factor`.
    pub replicas: Option<Option<i32>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateKafkaHfTopicRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(name: impl Into<String>) -> Self {
        Self {
            config: None,
            name: name.into(),
            partitions: None,
            replicas: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `config`.
    #[must_use]
    pub fn config(mut self, config: impl Into<std::collections::HashMap<String, String>>) -> Self {
        self.config = Some(config.into());
        self
    }

    /// Sets `partitions`.
    #[must_use]
    pub fn partitions(mut self, partitions: impl Into<i32>) -> Self {
        self.partitions = Some(partitions.into());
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

impl crate::models::codec::Decode for CreateKafkaHfTopicRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("config")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.optional("partitions")?;
        let field_3 = fields.nullable("replicas")?;
        let rest = fields.rest()?;
        Ok(Self {
            config: field_0,
            name: field_1,
            partitions: field_2,
            replicas: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateKafkaHfTopicRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "config", &self.config)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "partitions", &self.partitions)?;
        crate::models::codec::put_some(out, "replicas", &self.replicas)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateKafkaHfTopicRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateKafkaHfTopicRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
