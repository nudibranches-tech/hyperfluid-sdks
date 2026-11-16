// this file is @generated

/// Limits the agent enforces on its channels (`widget`, `matrix`, `slack`,
/// `discord`). Each unset field is the runtime's default and is never stored.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentChannelLimitsDto {
    /// Channel questions answered at once. Default 4.
    pub max_concurrent: Option<i32>,

    /// Longest channel question, in characters, at most 4000. Default 2000.
    pub max_question_length: Option<i32>,

    /// Questions one sender may ask back to back. Default 6.
    pub per_sender_burst: Option<i32>,

    /// Seconds for one sender to earn one more question. Default 20.
    pub per_sender_refill_seconds: Option<i32>,

    /// Questions answered per sliding 24 hours, per pool. Default 1000.
    pub questions_per_day: Option<i32>,

    /// Questions answered per sliding hour, per pool (the widget's, and the chat
    /// channels' together). Default 200.
    pub questions_per_hour: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentChannelLimitsDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            max_concurrent: None,
            max_question_length: None,
            per_sender_burst: None,
            per_sender_refill_seconds: None,
            questions_per_day: None,
            questions_per_hour: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `max_concurrent`.
    #[must_use]
    pub fn max_concurrent(mut self, max_concurrent: impl Into<i32>) -> Self {
        self.max_concurrent = Some(max_concurrent.into());
        self
    }

    /// Sets `max_question_length`.
    #[must_use]
    pub fn max_question_length(mut self, max_question_length: impl Into<i32>) -> Self {
        self.max_question_length = Some(max_question_length.into());
        self
    }

    /// Sets `per_sender_burst`.
    #[must_use]
    pub fn per_sender_burst(mut self, per_sender_burst: impl Into<i32>) -> Self {
        self.per_sender_burst = Some(per_sender_burst.into());
        self
    }

    /// Sets `per_sender_refill_seconds`.
    #[must_use]
    pub fn per_sender_refill_seconds(mut self, per_sender_refill_seconds: impl Into<i32>) -> Self {
        self.per_sender_refill_seconds = Some(per_sender_refill_seconds.into());
        self
    }

    /// Sets `questions_per_day`.
    #[must_use]
    pub fn questions_per_day(mut self, questions_per_day: impl Into<i32>) -> Self {
        self.questions_per_day = Some(questions_per_day.into());
        self
    }

    /// Sets `questions_per_hour`.
    #[must_use]
    pub fn questions_per_hour(mut self, questions_per_hour: impl Into<i32>) -> Self {
        self.questions_per_hour = Some(questions_per_hour.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentChannelLimitsDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("max_concurrent")?;
        let field_1 = fields.optional("max_question_length")?;
        let field_2 = fields.optional("per_sender_burst")?;
        let field_3 = fields.optional("per_sender_refill_seconds")?;
        let field_4 = fields.optional("questions_per_day")?;
        let field_5 = fields.optional("questions_per_hour")?;
        let rest = fields.rest()?;
        Ok(Self {
            max_concurrent: field_0,
            max_question_length: field_1,
            per_sender_burst: field_2,
            per_sender_refill_seconds: field_3,
            questions_per_day: field_4,
            questions_per_hour: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentChannelLimitsDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "max_concurrent", &self.max_concurrent)?;
        crate::models::codec::put_some(out, "max_question_length", &self.max_question_length)?;
        crate::models::codec::put_some(out, "per_sender_burst", &self.per_sender_burst)?;
        crate::models::codec::put_some(
            out,
            "per_sender_refill_seconds",
            &self.per_sender_refill_seconds,
        )?;
        crate::models::codec::put_some(out, "questions_per_day", &self.questions_per_day)?;
        crate::models::codec::put_some(out, "questions_per_hour", &self.questions_per_hour)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentChannelLimitsDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentChannelLimitsDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
