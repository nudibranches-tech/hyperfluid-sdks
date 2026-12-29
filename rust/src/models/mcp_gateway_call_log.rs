// this file is @generated
use super::{
    audit_credential::AuditCredential, audit_phase::AuditPhase, call_outcome::CallOutcome,
    mcp_operation::McpOperation,
};

/// One record of an MCP gateway call.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct McpGatewayCallLog {
    /// The user a personal key acts for (`users.id`).
    pub acts_for_user_id: Option<uuid::Uuid>,

    /// HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key.
    pub body_hmac: Option<String>,

    pub bytes_in: i64,

    pub bytes_out: i64,

    pub call_id: uuid::Uuid,

    pub credential: AuditCredential,

    pub data_tags: Vec<String>,

    /// SHA-256 of the approved tool definition.
    pub definition_hash: Option<String>,

    pub duration_ms: Option<i64>,

    /// The catalog entry the server comes from.
    pub entry: Option<String>,

    pub operation: McpOperation,

    pub organization_id: uuid::Uuid,

    pub outcome: Option<CallOutcome>,

    pub phase: AuditPhase,

    pub protocol_version: Option<String>,

    /// A short machine-readable reason when the call did not succeed.
    pub reason: Option<String>,

    /// Derived from the organization, the call and the phase: writing the same
    /// moment of the same call twice leaves one record.
    pub record_id: uuid::Uuid,

    /// How many identical refusals the record stands for; 1 otherwise.
    pub repeated: i32,

    pub required_certifications: Vec<String>,

    /// `<server>`, or `<server>/<tool>`.
    pub resource_id: String,

    pub server: String,

    pub tool: Option<String>,

    pub upstream_host: Option<String>,

    pub upstream_status: Option<i32>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl McpGatewayCallLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes_in: i64,
        bytes_out: i64,
        call_id: uuid::Uuid,
        credential: impl Into<AuditCredential>,
        data_tags: Vec<String>,
        operation: impl Into<McpOperation>,
        organization_id: uuid::Uuid,
        phase: impl Into<AuditPhase>,
        record_id: uuid::Uuid,
        repeated: i32,
        required_certifications: Vec<String>,
        resource_id: impl Into<String>,
        server: impl Into<String>,
    ) -> Self {
        Self {
            acts_for_user_id: None,
            body_hmac: None,
            bytes_in,
            bytes_out,
            call_id,
            credential: credential.into(),
            data_tags,
            definition_hash: None,
            duration_ms: None,
            entry: None,
            operation: operation.into(),
            organization_id,
            outcome: None,
            phase: phase.into(),
            protocol_version: None,
            reason: None,
            record_id,
            repeated,
            required_certifications,
            resource_id: resource_id.into(),
            server: server.into(),
            tool: None,
            upstream_host: None,
            upstream_status: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for McpGatewayCallLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("acts_for_user_id")?;
        let field_1 = fields.optional("body_hmac")?;
        let field_2 = fields.required("bytes_in")?;
        let field_3 = fields.required("bytes_out")?;
        let field_4 = fields.required("call_id")?;
        let field_5 = fields.required("credential")?;
        let field_6 = fields.required("data_tags")?;
        let field_7 = fields.optional("definition_hash")?;
        let field_8 = fields.optional("duration_ms")?;
        let field_9 = fields.optional("entry")?;
        let field_10 = fields.required("operation")?;
        let field_11 = fields.required("organization_id")?;
        let field_12 = fields.optional("outcome")?;
        let field_13 = fields.required("phase")?;
        let field_14 = fields.optional("protocol_version")?;
        let field_15 = fields.optional("reason")?;
        let field_16 = fields.required("record_id")?;
        let field_17 = fields.required("repeated")?;
        let field_18 = fields.required("required_certifications")?;
        let field_19 = fields.required("resource_id")?;
        let field_20 = fields.required("server")?;
        let field_21 = fields.optional("tool")?;
        let field_22 = fields.optional("upstream_host")?;
        let field_23 = fields.optional("upstream_status")?;
        let rest = fields.rest()?;
        Ok(Self {
            acts_for_user_id: field_0,
            body_hmac: field_1,
            bytes_in: field_2,
            bytes_out: field_3,
            call_id: field_4,
            credential: field_5,
            data_tags: field_6,
            definition_hash: field_7,
            duration_ms: field_8,
            entry: field_9,
            operation: field_10,
            organization_id: field_11,
            outcome: field_12,
            phase: field_13,
            protocol_version: field_14,
            reason: field_15,
            record_id: field_16,
            repeated: field_17,
            required_certifications: field_18,
            resource_id: field_19,
            server: field_20,
            tool: field_21,
            upstream_host: field_22,
            upstream_status: field_23,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for McpGatewayCallLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "acts_for_user_id", &self.acts_for_user_id)?;
        crate::models::codec::put_some(out, "body_hmac", &self.body_hmac)?;
        out.put("bytes_in", &self.bytes_in)?;
        out.put("bytes_out", &self.bytes_out)?;
        out.put("call_id", &self.call_id)?;
        out.put("credential", &self.credential)?;
        out.put("data_tags", &self.data_tags)?;
        crate::models::codec::put_some(out, "definition_hash", &self.definition_hash)?;
        crate::models::codec::put_some(out, "duration_ms", &self.duration_ms)?;
        crate::models::codec::put_some(out, "entry", &self.entry)?;
        out.put("operation", &self.operation)?;
        out.put("organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "outcome", &self.outcome)?;
        out.put("phase", &self.phase)?;
        crate::models::codec::put_some(out, "protocol_version", &self.protocol_version)?;
        crate::models::codec::put_some(out, "reason", &self.reason)?;
        out.put("record_id", &self.record_id)?;
        out.put("repeated", &self.repeated)?;
        out.put("required_certifications", &self.required_certifications)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("server", &self.server)?;
        crate::models::codec::put_some(out, "tool", &self.tool)?;
        crate::models::codec::put_some(out, "upstream_host", &self.upstream_host)?;
        crate::models::codec::put_some(out, "upstream_status", &self.upstream_status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for McpGatewayCallLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for McpGatewayCallLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
