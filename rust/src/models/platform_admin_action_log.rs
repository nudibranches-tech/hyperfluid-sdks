// this file is @generated

/// Audit payload for a cockpit mutation. `actor` is the platform admin's
/// validated token subject (`sub`); the email, when the token carries one, is
/// beside it in `actor_email`. Rows written before `actor_email` existed hold
/// the email (or the subject) in `actor` and no `actor_email`, and so do the rows of the
/// internal CVE policy routes until #5896; `action` is a stable machine key
/// (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
/// `feature_override_cleared`); `details` carries the action-specific payload
/// as string key/values (new plan slug, the limits written, the flag…) —
/// stringly-typed so the event enum keeps its `Eq` derive.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlatformAdminActionLog {
    pub action: String,

    pub actor: String,

    /// The platform admin's email when the token carries one: informational,
    /// the IdP lets the user change it.
    pub actor_email: Option<String>,

    pub details: std::collections::HashMap<String, serde_json::Value>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlatformAdminActionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        actor: impl Into<String>,
        details: std::collections::HashMap<String, serde_json::Value>,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            actor_email: None,
            details,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlatformAdminActionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.optional("actor_email")?;
        let field_3 = fields.required("details")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            actor_email: field_2,
            details: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlatformAdminActionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "actor_email", &self.actor_email)?;
        out.put("details", &self.details)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlatformAdminActionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlatformAdminActionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
