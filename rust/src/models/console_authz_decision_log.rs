// this file is @generated

/// Structured projection of a **control-plane** (console) authorization decision,
/// distilled from the raw OPA decision log for `console/authz/decision`. This is
/// the `event` payload stored for the `console_authz_decision` audit-log type and
/// rendered by the audit-log UI.
///
/// `organization_id` is the trusted scoping key (set by the PEP from the
/// authenticated request, never the client). Per-org isolation on read relies on
/// it: the read path filters `WHERE organization_id = $1` after an `is_viewer`
/// check, so a correctly-attributed org here is what prevents cross-org leakage.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ConsoleAuthzDecisionLog {
    /// The requested action key, e.g. `secret:create`.
    pub action: String,

    /// The decision outcome — `true` = allowed, `false` = denied.
    pub allow: bool,

    pub client_id: Option<String>,

    pub decision_id: String,

    pub organization_id: uuid::Uuid,

    /// "user" | "service_account" | "unknown".
    pub principal_kind: String,

    /// Canonical resource name the request targeted, `hrn:<org>:<type>:<id>`.
    pub resource_hrn: String,

    /// The `<id>` segment of the HRN (empty for collection/type-level requests).
    pub resource_id: Option<String>,

    /// The `<resource_type>` half of the action key, e.g. `secret`.
    pub resource_type: Option<String>,

    pub span_id: Option<String>,

    /// The principal's OPA subject (a user's OIDC `sub`, or a service account's
    /// `client_id`).
    pub subject: String,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ConsoleAuthzDecisionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        allow: bool,
        decision_id: impl Into<String>,
        organization_id: uuid::Uuid,
        principal_kind: impl Into<String>,
        resource_hrn: impl Into<String>,
        subject: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            allow,
            client_id: None,
            decision_id: decision_id.into(),
            organization_id,
            principal_kind: principal_kind.into(),
            resource_hrn: resource_hrn.into(),
            resource_id: None,
            resource_type: None,
            span_id: None,
            subject: subject.into(),
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ConsoleAuthzDecisionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("allow")?;
        let field_2 = fields.optional("client_id")?;
        let field_3 = fields.required("decision_id")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("principal_kind")?;
        let field_6 = fields.required("resource_hrn")?;
        let field_7 = fields.optional("resource_id")?;
        let field_8 = fields.optional("resource_type")?;
        let field_9 = fields.optional("span_id")?;
        let field_10 = fields.required("subject")?;
        let field_11 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            allow: field_1,
            client_id: field_2,
            decision_id: field_3,
            organization_id: field_4,
            principal_kind: field_5,
            resource_hrn: field_6,
            resource_id: field_7,
            resource_type: field_8,
            span_id: field_9,
            subject: field_10,
            trace_id: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ConsoleAuthzDecisionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("allow", &self.allow)?;
        crate::models::codec::put_some(out, "client_id", &self.client_id)?;
        out.put("decision_id", &self.decision_id)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("principal_kind", &self.principal_kind)?;
        out.put("resource_hrn", &self.resource_hrn)?;
        crate::models::codec::put_some(out, "resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "resource_type", &self.resource_type)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("subject", &self.subject)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ConsoleAuthzDecisionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ConsoleAuthzDecisionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
