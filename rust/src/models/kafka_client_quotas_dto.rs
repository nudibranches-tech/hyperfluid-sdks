// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct KafkaClientQuotasDto {
    /// Bytes per second a client may consume.
    pub consumer_byte_rate: Option<i64>,

    /// Bytes per second a client may produce.
    pub producer_byte_rate: Option<i64>,

    /// Share of the broker request handling time, in percent (1 to 1000).
    pub request_percentage: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaClientQuotasDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            consumer_byte_rate: None,
            producer_byte_rate: None,
            request_percentage: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `consumer_byte_rate`.
    #[must_use]
    pub fn consumer_byte_rate(mut self, consumer_byte_rate: impl Into<i64>) -> Self {
        self.consumer_byte_rate = Some(consumer_byte_rate.into());
        self
    }

    /// Sets `producer_byte_rate`.
    #[must_use]
    pub fn producer_byte_rate(mut self, producer_byte_rate: impl Into<i64>) -> Self {
        self.producer_byte_rate = Some(producer_byte_rate.into());
        self
    }

    /// Sets `request_percentage`.
    #[must_use]
    pub fn request_percentage(mut self, request_percentage: impl Into<i32>) -> Self {
        self.request_percentage = Some(request_percentage.into());
        self
    }
}

impl crate::models::codec::Decode for KafkaClientQuotasDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("consumer_byte_rate")?;
        let field_1 = fields.optional("producer_byte_rate")?;
        let field_2 = fields.optional("request_percentage")?;
        let rest = fields.rest()?;
        Ok(Self {
            consumer_byte_rate: field_0,
            producer_byte_rate: field_1,
            request_percentage: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaClientQuotasDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "consumer_byte_rate", &self.consumer_byte_rate)?;
        crate::models::codec::put_some(out, "producer_byte_rate", &self.producer_byte_rate)?;
        crate::models::codec::put_some(out, "request_percentage", &self.request_percentage)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaClientQuotasDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaClientQuotasDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
