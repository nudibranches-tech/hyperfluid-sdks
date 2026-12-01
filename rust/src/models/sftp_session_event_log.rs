// this file is @generated
use super::sftp_session_event_kind::SftpSessionEventKind;

/// A connection-level event of the SFTP front: a login, a failed login, a ban, a
/// pre-auth refusal or a disconnect (s0 ADR-014 D13, `path = sftp/session`).
///
/// `organization_id` is the organization whose **endpoint** received the
/// connection, read from the gateway-set label, never from `login` or `tenant`
/// (both are client claims on a failed login). `suppressed_since_last` is a
/// count of budgeted events s0 did not record: it is stored as is, never
/// multiplied into events.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpSessionEventLog {
    pub allow: bool,

    /// `publickey` | `openssh-cert`.
    pub auth_method: Option<String>,

    pub bytes_in: Option<i64>,

    pub bytes_out: Option<i64>,

    pub cert_key_id: Option<String>,

    pub client_ip: String,

    /// `true` when the gateway cannot see the partner's address (it is the
    /// node's or a load balancer's): do not read `client_ip` as the partner's.
    pub client_ip_untrusted: bool,

    /// `auth_failed` only: the credential did not match (counts toward a ban).
    pub credential_mismatch: Option<bool>,

    pub decision_id: String,

    /// `disconnected` only.
    pub duration_secs: Option<i64>,

    pub event: SftpSessionEventKind,

    pub key_fingerprint: Option<String>,

    pub key_type: Option<String>,

    /// The login the client claimed; unverified unless the event is
    /// `auth_succeeded` or `disconnected`.
    pub login: Option<String>,

    pub operations: Option<i64>,

    pub organization_id: uuid::Uuid,

    pub reason: String,

    pub session_id: String,

    pub span_id: Option<String>,

    /// Budgeted events the gateway did not record since the last one it did;
    /// non-zero means the stream is sampled.
    pub suppressed_since_last: i64,

    pub tenant: Option<String>,

    pub trace_id: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpSessionEventLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        allow: bool,
        client_ip: impl Into<String>,
        client_ip_untrusted: bool,
        decision_id: impl Into<String>,
        event: impl Into<SftpSessionEventKind>,
        organization_id: uuid::Uuid,
        reason: impl Into<String>,
        session_id: impl Into<String>,
        suppressed_since_last: i64,
    ) -> Self {
        Self {
            allow,
            auth_method: None,
            bytes_in: None,
            bytes_out: None,
            cert_key_id: None,
            client_ip: client_ip.into(),
            client_ip_untrusted,
            credential_mismatch: None,
            decision_id: decision_id.into(),
            duration_secs: None,
            event: event.into(),
            key_fingerprint: None,
            key_type: None,
            login: None,
            operations: None,
            organization_id,
            reason: reason.into(),
            session_id: session_id.into(),
            span_id: None,
            suppressed_since_last,
            tenant: None,
            trace_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpSessionEventLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("allow")?;
        let field_1 = fields.optional("auth_method")?;
        let field_2 = fields.optional("bytes_in")?;
        let field_3 = fields.optional("bytes_out")?;
        let field_4 = fields.optional("cert_key_id")?;
        let field_5 = fields.required("client_ip")?;
        let field_6 = fields.required("client_ip_untrusted")?;
        let field_7 = fields.optional("credential_mismatch")?;
        let field_8 = fields.required("decision_id")?;
        let field_9 = fields.optional("duration_secs")?;
        let field_10 = fields.required("event")?;
        let field_11 = fields.optional("key_fingerprint")?;
        let field_12 = fields.optional("key_type")?;
        let field_13 = fields.optional("login")?;
        let field_14 = fields.optional("operations")?;
        let field_15 = fields.required("organization_id")?;
        let field_16 = fields.required("reason")?;
        let field_17 = fields.required("session_id")?;
        let field_18 = fields.optional("span_id")?;
        let field_19 = fields.required("suppressed_since_last")?;
        let field_20 = fields.optional("tenant")?;
        let field_21 = fields.optional("trace_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow: field_0,
            auth_method: field_1,
            bytes_in: field_2,
            bytes_out: field_3,
            cert_key_id: field_4,
            client_ip: field_5,
            client_ip_untrusted: field_6,
            credential_mismatch: field_7,
            decision_id: field_8,
            duration_secs: field_9,
            event: field_10,
            key_fingerprint: field_11,
            key_type: field_12,
            login: field_13,
            operations: field_14,
            organization_id: field_15,
            reason: field_16,
            session_id: field_17,
            span_id: field_18,
            suppressed_since_last: field_19,
            tenant: field_20,
            trace_id: field_21,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpSessionEventLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("allow", &self.allow)?;
        crate::models::codec::put_some(out, "auth_method", &self.auth_method)?;
        crate::models::codec::put_some(out, "bytes_in", &self.bytes_in)?;
        crate::models::codec::put_some(out, "bytes_out", &self.bytes_out)?;
        crate::models::codec::put_some(out, "cert_key_id", &self.cert_key_id)?;
        out.put("client_ip", &self.client_ip)?;
        out.put("client_ip_untrusted", &self.client_ip_untrusted)?;
        crate::models::codec::put_some(out, "credential_mismatch", &self.credential_mismatch)?;
        out.put("decision_id", &self.decision_id)?;
        crate::models::codec::put_some(out, "duration_secs", &self.duration_secs)?;
        out.put("event", &self.event)?;
        crate::models::codec::put_some(out, "key_fingerprint", &self.key_fingerprint)?;
        crate::models::codec::put_some(out, "key_type", &self.key_type)?;
        crate::models::codec::put_some(out, "login", &self.login)?;
        crate::models::codec::put_some(out, "operations", &self.operations)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("reason", &self.reason)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::put_some(out, "span_id", &self.span_id)?;
        out.put("suppressed_since_last", &self.suppressed_since_last)?;
        crate::models::codec::put_some(out, "tenant", &self.tenant)?;
        crate::models::codec::put_some(out, "trace_id", &self.trace_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpSessionEventLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpSessionEventLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
