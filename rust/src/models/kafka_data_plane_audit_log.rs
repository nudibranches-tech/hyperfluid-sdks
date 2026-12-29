// this file is @generated

/// Audit payload for an action through the Kafka data plane. The caller is the enclosing request's
/// `oauth_id`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct KafkaDataPlaneAuditLog {
    /// The caller as `<kind>:<console id>` (`user:<uuid>`, `service_account:<uuid>`).
    pub actor: String,

    pub details: std::collections::HashMap<String, serde_json::Value>,

    /// The stable event name, e.g. `kafka.messages.read`.
    pub event: String,

    pub harbor_id: uuid::Uuid,

    pub organization_id: uuid::Uuid,

    /// What was touched: the topic, the consumer group or the schema subject.
    pub resource: String,

    /// The Kafka service the action went through.
    pub service_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl KafkaDataPlaneAuditLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        details: std::collections::HashMap<String, serde_json::Value>,
        event: impl Into<String>,
        harbor_id: uuid::Uuid,
        organization_id: uuid::Uuid,
        resource: impl Into<String>,
        service_id: uuid::Uuid,
    ) -> Self {
        Self {
            actor: actor.into(),
            details,
            event: event.into(),
            harbor_id,
            organization_id,
            resource: resource.into(),
            service_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for KafkaDataPlaneAuditLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("details")?;
        let field_2 = fields.required("event")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("resource")?;
        let field_6 = fields.required("service_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            details: field_1,
            event: field_2,
            harbor_id: field_3,
            organization_id: field_4,
            resource: field_5,
            service_id: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for KafkaDataPlaneAuditLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("details", &self.details)?;
        out.put("event", &self.event)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("resource", &self.resource)?;
        out.put("service_id", &self.service_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for KafkaDataPlaneAuditLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for KafkaDataPlaneAuditLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
