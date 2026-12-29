// this file is @generated
use super::{
    code_always_allowed_dto::CodeAlwaysAllowedDto,
    code_blocked_destination::CodeBlockedDestination, workload_egress_status::WorkloadEgressStatus,
};

/// The sandbox's network: the egress lists its profile attaches, what the
/// platform resolved for them, and what was refused.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CodeSessionNetwork {
    pub always_allowed: Vec<CodeAlwaysAllowedDto>,

    /// Refused destinations over the last `window_secs`, most recent first.
    pub blocked: Vec<CodeBlockedDestination>,

    /// `false` when flow visibility is off or did not answer: `blocked` is then empty without
    /// meaning nothing was refused.
    pub blocked_available: bool,

    pub egress: Option<WorkloadEgressStatus>,

    /// The egress lists of the environment the session's profile attaches.
    pub lists: Vec<String>,

    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CodeSessionNetwork {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        always_allowed: Vec<CodeAlwaysAllowedDto>,
        blocked: Vec<CodeBlockedDestination>,
        blocked_available: bool,
        lists: Vec<String>,
        window_secs: i64,
    ) -> Self {
        Self {
            always_allowed,
            blocked,
            blocked_available,
            egress: None,
            lists,
            window_secs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CodeSessionNetwork {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("always_allowed")?;
        let field_1 = fields.required("blocked")?;
        let field_2 = fields.required("blocked_available")?;
        let field_3 = fields.optional("egress")?;
        let field_4 = fields.required("lists")?;
        let field_5 = fields.required("window_secs")?;
        let rest = fields.rest()?;
        Ok(Self {
            always_allowed: field_0,
            blocked: field_1,
            blocked_available: field_2,
            egress: field_3,
            lists: field_4,
            window_secs: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CodeSessionNetwork {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("always_allowed", &self.always_allowed)?;
        out.put("blocked", &self.blocked)?;
        out.put("blocked_available", &self.blocked_available)?;
        crate::models::codec::put_some(out, "egress", &self.egress)?;
        out.put("lists", &self.lists)?;
        out.put("window_secs", &self.window_secs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CodeSessionNetwork {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CodeSessionNetwork {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
