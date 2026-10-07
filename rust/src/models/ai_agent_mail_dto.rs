// this file is @generated
use serde::{Deserialize, Serialize};

use super::ai_agent_mail_mode_dto::AiAgentMailModeDto;

/// Mailbox configuration for the `mail` interface: one account used for both
/// IMAP (inbound) and SMTP (replies).
///
/// Every field below `mode` besides `display_name`/`allowed_senders` is
/// meaningful, and accepted, **only** in `External` mode (FR6): a `Managed`
/// payload need not — and, per `validate_mail`, must not — set them.
#[derive(Clone, Debug, Default, PartialEq, Deserialize, Serialize)]
pub struct AiAgentMailDto {
    /// Senders the agent answers (substring/domain match against the parsed
    /// address). Empty = answer everyone. Both modes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowed_senders: Option<Vec<String>>,

    /// Friendly name recipients see instead of the bare address
    /// (`Support Assistant <agent@example.com>`), so several agents sharing a
    /// domain stay distinguishable. Omit to fall back to the agent's name. Printable
    /// single-line text, at most 64 characters. Both modes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub display_name: Option<String>,

    /// From address on replies (usually the mailbox address). External mode
    /// only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_address: Option<String>,

    /// IMAP server host (e.g. `ssl0.ovh.net`). External mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub imap_host: Option<String>,

    /// IMAP port (993 for implicit TLS). External mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub imap_port: Option<i32>,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<AiAgentMailModeDto>,

    /// Id of a Passe Partout secret of type `plaintext` holding the mailbox
    /// password. External mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub password_secret_id: Option<uuid::Uuid>,

    /// SMTP server host (e.g. `ssl0.ovh.net`). External mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub smtp_host: Option<String>,

    /// SMTP port (465 implicit TLS, 587 STARTTLS). External mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub smtp_port: Option<i32>,

    /// TLS on the mail connections; defaults to `true` when omitted. Disable
    /// only for in-cluster dev servers. External mode only — a managed payload
    /// must leave it unset (managed mode is always in-cluster plaintext), and
    /// an explicit value is rejected there like every other external-only
    /// field rather than silently overridden.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub use_tls: Option<bool>,

    /// Login for both IMAP and SMTP (usually the mailbox address). External
    /// mode only.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub username: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
}
