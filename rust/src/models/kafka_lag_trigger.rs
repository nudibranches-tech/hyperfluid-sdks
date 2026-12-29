// this file is @generated

/// Scales the app on the lag of a consumer group of a `KafkaHFService` of the harbor, read as one
/// of its `application` clients.
#[derive(Clone, Debug, PartialEq)]
pub struct KafkaLagTrigger {
    /// Lag at which the app wakes from zero replicas. Absent: the autoscaler's default.
    pub activation_lag_threshold: Option<i32>,

    /// Name of the `KafkaHFClient` in the app's namespace. It must belong to
    /// `service` and have the `application` role.
    pub client: String,

    /// Consumer group whose lag is measured.
    pub consumer_group: String,

    /// Messages of lag per replica above which the app scales out.
    pub lag_threshold: i32,

    /// Name of the `KafkaHFService` in the app's namespace.
    pub service: String,

    /// Topic the group consumes. One literal topic name, no pattern.
    pub topic: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaLagTrigger {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        client: impl Into<String>,
        consumer_group: impl Into<String>,
        lag_threshold: i32,
        service: impl Into<String>,
        topic: impl Into<String>,
    ) -> Self {
        Self {
            activation_lag_threshold: None,
            client: client.into(),
            consumer_group: consumer_group.into(),
            lag_threshold,
            service: service.into(),
            topic: topic.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `activation_lag_threshold`.
    #[must_use]
    pub fn activation_lag_threshold(mut self, activation_lag_threshold: impl Into<i32>) -> Self {
        self.activation_lag_threshold = Some(activation_lag_threshold.into());
        self
    }
}

impl crate::models::codec::Decode for KafkaLagTrigger {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("activationLagThreshold")?;
        let field_1 = fields.required("client")?;
        let field_2 = fields.required("consumerGroup")?;
        let field_3 = fields.required("lagThreshold")?;
        let field_4 = fields.required("service")?;
        let field_5 = fields.required("topic")?;
        let rest = fields.rest()?;
        Ok(Self {
            activation_lag_threshold: field_0,
            client: field_1,
            consumer_group: field_2,
            lag_threshold: field_3,
            service: field_4,
            topic: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaLagTrigger {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "activationLagThreshold",
            &self.activation_lag_threshold,
        )?;
        out.put("client", &self.client)?;
        out.put("consumerGroup", &self.consumer_group)?;
        out.put("lagThreshold", &self.lag_threshold)?;
        out.put("service", &self.service)?;
        out.put("topic", &self.topic)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaLagTrigger {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaLagTrigger {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
