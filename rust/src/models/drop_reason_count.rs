// this file is @generated

/// How many flows were dropped for one reason.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DropReasonCount {
    pub flows: i64,

    /// The end of the last window with a drop of this reason.
    pub last_seen: Option<chrono::DateTime<chrono::Utc>>,

    /// The reason is a policy denial: the drop a missing link causes.
    pub policy_denied: bool,

    /// The reason as the network layer names it. A client translates the ones it knows and shows
    /// the raw value otherwise.
    pub reason: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DropReasonCount {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flows: i64, policy_denied: bool, reason: impl Into<String>) -> Self {
        Self {
            flows,
            last_seen: None,
            policy_denied,
            reason: reason.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DropReasonCount {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("flows")?;
        let field_1 = fields.optional("last_seen")?;
        let field_2 = fields.required("policy_denied")?;
        let field_3 = fields.required("reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            flows: field_0,
            last_seen: field_1,
            policy_denied: field_2,
            reason: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DropReasonCount {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("flows", &self.flows)?;
        crate::models::codec::put_some(out, "last_seen", &self.last_seen)?;
        out.put("policy_denied", &self.policy_denied)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DropReasonCount {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DropReasonCount {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
