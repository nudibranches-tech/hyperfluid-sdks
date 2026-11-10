// this file is @generated

/// Mail activity counters as reported by the agent runtime. In-memory on the
/// pod: they reset on restart (persistent activity is a later milestone).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AiAgentMailStatsResponse {
    /// Whether the runtime has the mail interface configured.
    pub enabled: bool,

    /// Messages that could not be handled: an error reply, or a reply given up on
    /// after its send failed repeatedly. NOT incremented while a reply is still
    /// being retried — see `undelivered` for that.
    pub errors: i64,

    /// Messages dropped by the sender allowlist.
    pub ignored_senders: i64,

    /// RFC3339 timestamp of the last successful reply.
    pub last_reply_at: Option<String>,

    /// Messages fetched and processed, whatever the outcome.
    pub received: i64,

    /// Answers emailed back.
    pub replied: i64,

    /// Replies generated but not yet delivered, waiting on a send that keeps
    /// failing. A gauge, not a counter: it returns to zero when they go out or are
    /// given up on (at which point `errors` counts one).
    ///
    /// `serde(default)` so a console talking to an agent from before this field
    /// existed — mid-rollout — reads zero instead of failing the whole response.
    pub undelivered: Option<i64>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMailStatsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        enabled: bool,
        errors: i64,
        ignored_senders: i64,
        received: i64,
        replied: i64,
    ) -> Self {
        Self {
            enabled,
            errors,
            ignored_senders,
            last_reply_at: None,
            received,
            replied,
            undelivered: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentMailStatsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("enabled")?;
        let field_1 = fields.required("errors")?;
        let field_2 = fields.required("ignored_senders")?;
        let field_3 = fields.optional("last_reply_at")?;
        let field_4 = fields.required("received")?;
        let field_5 = fields.required("replied")?;
        let field_6 = fields.optional("undelivered")?;
        let rest = fields.rest()?;
        Ok(Self {
            enabled: field_0,
            errors: field_1,
            ignored_senders: field_2,
            last_reply_at: field_3,
            received: field_4,
            replied: field_5,
            undelivered: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMailStatsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("enabled", &self.enabled)?;
        out.put("errors", &self.errors)?;
        out.put("ignored_senders", &self.ignored_senders)?;
        crate::models::codec::put_some(out, "last_reply_at", &self.last_reply_at)?;
        out.put("received", &self.received)?;
        out.put("replied", &self.replied)?;
        crate::models::codec::put_some(out, "undelivered", &self.undelivered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMailStatsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMailStatsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
