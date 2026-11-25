// this file is @generated

/// Audit payload for an edge of the network map that was cut or restored
/// (#5723), by an organization member from the console or a platform
/// administrator from the cockpit.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct NetworkEdgeAuditLog {
    /// The principal: `user:<uuid>`, `service_account:<uuid>` or
    /// `platform_admin:<subject>`.
    pub actor: String,

    /// The declaration the cut was written to: `service_link`,
    /// `public_ingress` or `internet_egress`.
    pub declaration_kind: String,

    /// The object that carries it: the service link, or the `ContainerApp`.
    pub declaration_name: String,

    pub destination: String,

    /// The stored edge the caller acted on.
    pub edge_id: uuid::Uuid,

    pub harbor: String,

    pub harbor_id: uuid::Uuid,

    /// `organization` or `platform`: whose lock the cut is.
    pub owner: String,

    /// The destination port, `None` for a protocol without one.
    pub port: Option<i32>,

    pub protocol: String,

    /// Why, as the caller wrote it.
    pub reason: String,

    /// `<harbor_slug>/<declaring object name>`, named `resource_id` so the
    /// audit-log API's `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    /// The edge's peers, as the map keys them.
    pub source: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NetworkEdgeAuditLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: impl Into<String>,
        declaration_kind: impl Into<String>,
        declaration_name: impl Into<String>,
        destination: impl Into<String>,
        edge_id: uuid::Uuid,
        harbor: impl Into<String>,
        harbor_id: uuid::Uuid,
        owner: impl Into<String>,
        protocol: impl Into<String>,
        reason: impl Into<String>,
        resource_id: impl Into<String>,
        source: impl Into<String>,
    ) -> Self {
        Self {
            actor: actor.into(),
            declaration_kind: declaration_kind.into(),
            declaration_name: declaration_name.into(),
            destination: destination.into(),
            edge_id,
            harbor: harbor.into(),
            harbor_id,
            owner: owner.into(),
            port: None,
            protocol: protocol.into(),
            reason: reason.into(),
            resource_id: resource_id.into(),
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for NetworkEdgeAuditLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("declaration_kind")?;
        let field_2 = fields.required("declaration_name")?;
        let field_3 = fields.required("destination")?;
        let field_4 = fields.required("edge_id")?;
        let field_5 = fields.required("harbor")?;
        let field_6 = fields.required("harbor_id")?;
        let field_7 = fields.required("owner")?;
        let field_8 = fields.optional("port")?;
        let field_9 = fields.required("protocol")?;
        let field_10 = fields.required("reason")?;
        let field_11 = fields.required("resource_id")?;
        let field_12 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            declaration_kind: field_1,
            declaration_name: field_2,
            destination: field_3,
            edge_id: field_4,
            harbor: field_5,
            harbor_id: field_6,
            owner: field_7,
            port: field_8,
            protocol: field_9,
            reason: field_10,
            resource_id: field_11,
            source: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NetworkEdgeAuditLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("declaration_kind", &self.declaration_kind)?;
        out.put("declaration_name", &self.declaration_name)?;
        out.put("destination", &self.destination)?;
        out.put("edge_id", &self.edge_id)?;
        out.put("harbor", &self.harbor)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("owner", &self.owner)?;
        crate::models::codec::put_some(out, "port", &self.port)?;
        out.put("protocol", &self.protocol)?;
        out.put("reason", &self.reason)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NetworkEdgeAuditLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NetworkEdgeAuditLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
