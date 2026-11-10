// this file is @generated

/// Whether this agent has its conversation memory, as the POD reports it.
///
/// Deliberately not read from `AiAgent.status.sessions`, which the operator
/// publishes: that says what the platform provisioned and mounted, this says
/// whether the pod can use it, and the two have been measured disagreeing in both
/// directions — a Ready database and role no pod could reach, and unreadable
/// credentials on pods that were connected and remembering fine. The console asks
/// the pod, because the pod is the only one that knows.
/// `Default` is "no memory reported", which is what an agent pod from before this
/// block existed means — see `RuntimeStats::sessions`.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct AiAgentMemoryResponse {
    /// Whether a conversation database was configured for this agent at all.
    ///
    /// Separate from `connected` so the console can tell "this harbour has no
    /// conversation database, as configured" from "it has one and this agent cannot
    /// reach it". With one flag, an agent that was never given a database would read
    /// as broken forever.
    ///
    /// `serde(default)` so a console talking to an agent from before this field
    /// existed — mid-rollout — reads false instead of failing the whole response.
    pub configured: Option<bool>,

    /// Whether it is connected right now. `true` means this agent remembers the
    /// conversation it is in.
    pub connected: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMemoryResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            configured: None,
            connected: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AiAgentMemoryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("configured")?;
        let field_1 = fields.optional("connected")?;
        let rest = fields.rest()?;
        Ok(Self {
            configured: field_0,
            connected: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMemoryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "configured", &self.configured)?;
        crate::models::codec::put_some(out, "connected", &self.connected)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMemoryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMemoryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
