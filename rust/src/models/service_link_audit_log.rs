// this file is @generated
use super::service_link_audit_endpoint::ServiceLinkAuditEndpoint;

/// Audit payload for a service link created or deleted through the console.
/// The actor is the enclosing request's `oauth_id`; `actor_kind` says whether
/// that is a `user` or a `service_account`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ServiceLinkAuditLog {
    /// `user` or `service_account`.
    pub actor_kind: String,

    pub consumer: ServiceLinkAuditEndpoint,

    pub harbor: String,

    pub harbor_id: uuid::Uuid,

    /// The ServiceLink object name.
    pub link: String,

    /// The ports the link names, as the creator asked for them: port names
    /// (`ssh`) for a virtual machine target, `<port>/<protocol>` pairs
    /// otherwise. Empty when the operator resolves the default.
    pub ports: Vec<String>,

    /// What those ports resolved to when the event was recorded, as
    /// `<port>/<protocol>`: against the target's declaration at create, and the
    /// ports the link had opened at delete. A name can later be rebound to
    /// another number, so `ports` alone does not say which port was opened.
    pub resolved_ports: Option<Vec<String>>,

    /// `<harbor_slug>/<link_name>`, named `resource_id` so the audit-log API's
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub target: ServiceLinkAuditEndpoint,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ServiceLinkAuditLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor_kind: impl Into<String>,
        consumer: ServiceLinkAuditEndpoint,
        harbor: impl Into<String>,
        harbor_id: uuid::Uuid,
        link: impl Into<String>,
        ports: Vec<String>,
        resource_id: impl Into<String>,
        target: ServiceLinkAuditEndpoint,
    ) -> Self {
        Self {
            actor_kind: actor_kind.into(),
            consumer,
            harbor: harbor.into(),
            harbor_id,
            link: link.into(),
            ports,
            resolved_ports: None,
            resource_id: resource_id.into(),
            target,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ServiceLinkAuditLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor_kind")?;
        let field_1 = fields.required("consumer")?;
        let field_2 = fields.required("harbor")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("link")?;
        let field_5 = fields.required("ports")?;
        let field_6 = fields.optional("resolved_ports")?;
        let field_7 = fields.required("resource_id")?;
        let field_8 = fields.required("target")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor_kind: field_0,
            consumer: field_1,
            harbor: field_2,
            harbor_id: field_3,
            link: field_4,
            ports: field_5,
            resolved_ports: field_6,
            resource_id: field_7,
            target: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ServiceLinkAuditLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor_kind", &self.actor_kind)?;
        out.put("consumer", &self.consumer)?;
        out.put("harbor", &self.harbor)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("link", &self.link)?;
        out.put("ports", &self.ports)?;
        crate::models::codec::put_some(out, "resolved_ports", &self.resolved_ports)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("target", &self.target)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ServiceLinkAuditLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ServiceLinkAuditLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
