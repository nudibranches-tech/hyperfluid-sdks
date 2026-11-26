// this file is @generated
use super::{
    platform_uplink_action::PlatformUplinkAction,
    platform_uplink_actor_kind::PlatformUplinkActorKind,
};

/// Audit payload of the platform uplink (ADR-0071). Rows carry no
/// organization and the nil `oauth_id`: the actor is here.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlatformUplinkEventLog {
    pub action: PlatformUplinkAction,

    /// The platform admin's validated token subject (`sub`), or the uplink's
    /// ServiceAccount username as the token review reported it.
    pub actor: String,

    /// The platform admin's email when the token carries one: informational,
    /// the IdP lets the user change it. Never set for an uplink or the console.
    pub actor_email: Option<String>,

    pub actor_kind: PlatformUplinkActorKind,

    pub close_code: Option<i32>,

    /// The class of an `uplink_read` or `day_sent` record.
    pub data_class: Option<String>,

    pub data_classes: Option<Vec<String>>,

    pub day: Option<chrono::NaiveDate>,

    pub endpoint_host: Option<String>,

    pub generation: Option<i64>,

    pub key_id: Option<String>,

    pub line_count: Option<i32>,

    pub organization_count: Option<i32>,

    pub organization_scope: Option<String>,

    pub part_count: Option<i32>,

    /// `UplinkFailure::as_str()`.
    pub reason: Option<String>,

    pub revision: Option<i64>,

    pub uplink: String,

    pub uplink_uid: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlatformUplinkEventLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<PlatformUplinkAction>,
        actor: impl Into<String>,
        actor_kind: impl Into<PlatformUplinkActorKind>,
        uplink: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            actor: actor.into(),
            actor_email: None,
            actor_kind: actor_kind.into(),
            close_code: None,
            data_class: None,
            data_classes: None,
            day: None,
            endpoint_host: None,
            generation: None,
            key_id: None,
            line_count: None,
            organization_count: None,
            organization_scope: None,
            part_count: None,
            reason: None,
            revision: None,
            uplink: uplink.into(),
            uplink_uid: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlatformUplinkEventLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("actor")?;
        let field_2 = fields.optional("actor_email")?;
        let field_3 = fields.required("actor_kind")?;
        let field_4 = fields.optional("close_code")?;
        let field_5 = fields.optional("data_class")?;
        let field_6 = fields.optional("data_classes")?;
        let field_7 = fields.optional("day")?;
        let field_8 = fields.optional("endpoint_host")?;
        let field_9 = fields.optional("generation")?;
        let field_10 = fields.optional("key_id")?;
        let field_11 = fields.optional("line_count")?;
        let field_12 = fields.optional("organization_count")?;
        let field_13 = fields.optional("organization_scope")?;
        let field_14 = fields.optional("part_count")?;
        let field_15 = fields.optional("reason")?;
        let field_16 = fields.optional("revision")?;
        let field_17 = fields.required("uplink")?;
        let field_18 = fields.optional("uplink_uid")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            actor: field_1,
            actor_email: field_2,
            actor_kind: field_3,
            close_code: field_4,
            data_class: field_5,
            data_classes: field_6,
            day: field_7,
            endpoint_host: field_8,
            generation: field_9,
            key_id: field_10,
            line_count: field_11,
            organization_count: field_12,
            organization_scope: field_13,
            part_count: field_14,
            reason: field_15,
            revision: field_16,
            uplink: field_17,
            uplink_uid: field_18,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlatformUplinkEventLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("actor", &self.actor)?;
        crate::models::codec::put_some(out, "actor_email", &self.actor_email)?;
        out.put("actor_kind", &self.actor_kind)?;
        crate::models::codec::put_some(out, "close_code", &self.close_code)?;
        crate::models::codec::put_some(out, "data_class", &self.data_class)?;
        crate::models::codec::put_some(out, "data_classes", &self.data_classes)?;
        crate::models::codec::put_some(out, "day", &self.day)?;
        crate::models::codec::put_some(out, "endpoint_host", &self.endpoint_host)?;
        crate::models::codec::put_some(out, "generation", &self.generation)?;
        crate::models::codec::put_some(out, "key_id", &self.key_id)?;
        crate::models::codec::put_some(out, "line_count", &self.line_count)?;
        crate::models::codec::put_some(out, "organization_count", &self.organization_count)?;
        crate::models::codec::put_some(out, "organization_scope", &self.organization_scope)?;
        crate::models::codec::put_some(out, "part_count", &self.part_count)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        out.put("uplink", &self.uplink)?;
        crate::models::codec::put_some(out, "uplink_uid", &self.uplink_uid)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlatformUplinkEventLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlatformUplinkEventLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
