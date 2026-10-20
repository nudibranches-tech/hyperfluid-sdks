// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    inbound_email_destination_config::InboundEmailDestinationConfig,
    inbound_email_extraction_config::InboundEmailExtractionConfig,
    inbound_email_security_config::InboundEmailSecurityConfig,
    inbound_email_source_config::InboundEmailSourceConfig, pipeline_metadata::PipelineMetadata,
    sender_pattern::SenderPattern,
};

/// InboundEmail: extract attachments from incoming emails (IMAP, SMTP, etc.) and load into S3
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
pub struct CreatePipelineRequestV2InboundEmailVariant {
    /// Optional allowlist of sender patterns. When non-empty, only emails whose
    /// `From` address matches at least one pattern are processed; all others are
    /// skipped and marked as seen without uploading attachments.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub allowed_senders: Option<Vec<SenderPattern>>,

    pub destination: InboundEmailDestinationConfig,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub extraction: Option<InboundEmailExtractionConfig>,

    pub pipeline: PipelineMetadata,

    #[serde(skip_serializing_if = "Option::is_none")]
    pub security: Option<InboundEmailSecurityConfig>,

    pub source: InboundEmailSourceConfig,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreatePipelineRequestV2InboundEmailVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: InboundEmailDestinationConfig,
        pipeline: PipelineMetadata,
        source: InboundEmailSourceConfig,
    ) -> Self {
        Self {
            allowed_senders: None,
            destination,
            extraction: None,
            pipeline,
            security: None,
            source,
            r#type: "inbound_email".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allowed_senders`.
    #[must_use]
    pub fn allowed_senders(mut self, allowed_senders: impl Into<Vec<SenderPattern>>) -> Self {
        self.allowed_senders = Some(allowed_senders.into());
        self
    }

    /// Sets `extraction`.
    #[must_use]
    pub fn extraction(mut self, extraction: impl Into<InboundEmailExtractionConfig>) -> Self {
        self.extraction = Some(extraction.into());
        self
    }

    /// Sets `security`.
    #[must_use]
    pub fn security(mut self, security: impl Into<InboundEmailSecurityConfig>) -> Self {
        self.security = Some(security.into());
        self
    }
}
