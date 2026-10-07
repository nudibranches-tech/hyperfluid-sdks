// this file is @generated
use serde::{Deserialize, Serialize};

use super::{
    inbound_email_destination_config::InboundEmailDestinationConfig,
    inbound_email_extraction_config::InboundEmailExtractionConfig,
    inbound_email_security_config::InboundEmailSecurityConfig,
    inbound_email_source_config::InboundEmailSourceConfig, pipeline_metadata::PipelineMetadata,
    sender_pattern::SenderPattern,
};

/// Inbound email pipeline request: extract attachments from incoming emails and land to S3.
/// Transport-agnostic — the `source` config determines how emails are received (IMAP, SMTP, etc.)
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct CreateInboundEmailPipelineRequest {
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

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateInboundEmailPipelineRequest {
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
            extra: serde_json::Map::new(),
        }
    }
}
