// this file is @generated
use super::ai_agent_mail_mode_dto::AiAgentMailModeDto;

/// Mailbox configuration for the `mail` interface: one account used for both
/// IMAP (inbound) and SMTP (replies).
///
/// Every field below `mode` besides `display_name`/`allowed_senders` is
/// meaningful, and accepted, **only** in `External` mode (FR6): a `Managed`
/// payload need not — and, per `validate_mail`, must not — set them.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct AiAgentMailDto {
    /// Senders the agent answers (substring/domain match against the parsed
    /// address). Empty = answer everyone. Both modes.
    pub allowed_senders: Option<Vec<String>>,

    /// Friendly name recipients see instead of the bare address
    /// (`Support Assistant <agent@example.com>`), so several agents sharing a
    /// domain stay distinguishable. Omit to fall back to the agent's name. Printable
    /// single-line text, at most 64 characters. Both modes.
    pub display_name: Option<String>,

    /// From address on replies (usually the mailbox address). External mode
    /// only.
    pub from_address: Option<String>,

    /// IMAP server host (e.g. `ssl0.ovh.net`). External mode only.
    pub imap_host: Option<String>,

    /// IMAP port (993 for implicit TLS). External mode only.
    pub imap_port: Option<i32>,

    pub mode: Option<AiAgentMailModeDto>,

    /// Id of a Passe Partout secret of type `plaintext` holding the mailbox
    /// password. External mode only.
    pub password_secret_id: Option<uuid::Uuid>,

    /// SMTP server host (e.g. `ssl0.ovh.net`). External mode only.
    pub smtp_host: Option<String>,

    /// SMTP port (465 implicit TLS, 587 STARTTLS). External mode only.
    pub smtp_port: Option<i32>,

    /// TLS on the mail connections; defaults to `true` when omitted. Disable
    /// only for in-cluster dev servers. External mode only — a managed payload
    /// must leave it unset (managed mode is always in-cluster plaintext), and
    /// an explicit value is rejected there like every other external-only
    /// field rather than silently overridden.
    pub use_tls: Option<bool>,

    /// Login for both IMAP and SMTP (usually the mailbox address). External
    /// mode only.
    pub username: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AiAgentMailDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allowed_senders: None,
            display_name: None,
            from_address: None,
            imap_host: None,
            imap_port: None,
            mode: None,
            password_secret_id: None,
            smtp_host: None,
            smtp_port: None,
            use_tls: None,
            username: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_senders`.
    #[must_use]
    pub fn allowed_senders(mut self, allowed_senders: impl Into<Vec<String>>) -> Self {
        self.allowed_senders = Some(allowed_senders.into());
        self
    }

    /// Sets `display_name`.
    #[must_use]
    pub fn display_name(mut self, display_name: impl Into<String>) -> Self {
        self.display_name = Some(display_name.into());
        self
    }

    /// Sets `from_address`.
    #[must_use]
    pub fn from_address(mut self, from_address: impl Into<String>) -> Self {
        self.from_address = Some(from_address.into());
        self
    }

    /// Sets `imap_host`.
    #[must_use]
    pub fn imap_host(mut self, imap_host: impl Into<String>) -> Self {
        self.imap_host = Some(imap_host.into());
        self
    }

    /// Sets `imap_port`.
    #[must_use]
    pub fn imap_port(mut self, imap_port: impl Into<i32>) -> Self {
        self.imap_port = Some(imap_port.into());
        self
    }

    /// Sets `mode`.
    #[must_use]
    pub fn mode(mut self, mode: impl Into<AiAgentMailModeDto>) -> Self {
        self.mode = Some(mode.into());
        self
    }

    /// Sets `password_secret_id`.
    #[must_use]
    pub fn password_secret_id(mut self, password_secret_id: impl Into<uuid::Uuid>) -> Self {
        self.password_secret_id = Some(password_secret_id.into());
        self
    }

    /// Sets `smtp_host`.
    #[must_use]
    pub fn smtp_host(mut self, smtp_host: impl Into<String>) -> Self {
        self.smtp_host = Some(smtp_host.into());
        self
    }

    /// Sets `smtp_port`.
    #[must_use]
    pub fn smtp_port(mut self, smtp_port: impl Into<i32>) -> Self {
        self.smtp_port = Some(smtp_port.into());
        self
    }

    /// Sets `use_tls`.
    #[must_use]
    pub fn use_tls(mut self, use_tls: impl Into<bool>) -> Self {
        self.use_tls = Some(use_tls.into());
        self
    }

    /// Sets `username`.
    #[must_use]
    pub fn username(mut self, username: impl Into<String>) -> Self {
        self.username = Some(username.into());
        self
    }
}

impl crate::models::codec::Decode for AiAgentMailDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowed_senders")?;
        let field_1 = fields.optional("display_name")?;
        let field_2 = fields.optional("from_address")?;
        let field_3 = fields.optional("imap_host")?;
        let field_4 = fields.optional("imap_port")?;
        let field_5 = fields.optional("mode")?;
        let field_6 = fields.optional("password_secret_id")?;
        let field_7 = fields.optional("smtp_host")?;
        let field_8 = fields.optional("smtp_port")?;
        let field_9 = fields.optional("use_tls")?;
        let field_10 = fields.optional("username")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_senders: field_0,
            display_name: field_1,
            from_address: field_2,
            imap_host: field_3,
            imap_port: field_4,
            mode: field_5,
            password_secret_id: field_6,
            smtp_host: field_7,
            smtp_port: field_8,
            use_tls: field_9,
            username: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AiAgentMailDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowed_senders", &self.allowed_senders)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        crate::models::codec::put_some(out, "from_address", &self.from_address)?;
        crate::models::codec::put_some(out, "imap_host", &self.imap_host)?;
        crate::models::codec::put_some(out, "imap_port", &self.imap_port)?;
        crate::models::codec::put_some(out, "mode", &self.mode)?;
        crate::models::codec::put_some(out, "password_secret_id", &self.password_secret_id)?;
        crate::models::codec::put_some(out, "smtp_host", &self.smtp_host)?;
        crate::models::codec::put_some(out, "smtp_port", &self.smtp_port)?;
        crate::models::codec::put_some(out, "use_tls", &self.use_tls)?;
        crate::models::codec::put_some(out, "username", &self.username)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AiAgentMailDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AiAgentMailDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
