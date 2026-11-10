// this file is @generated
use super::{
    decide_step_config::DecideStepConfig,
    inbound_email_destination_config::InboundEmailDestinationConfig,
    inbound_email_extraction_config::InboundEmailExtractionConfig,
    inbound_email_security_config::InboundEmailSecurityConfig,
    inbound_email_source_config::InboundEmailSourceConfig, pipeline_metadata::PipelineMetadata,
    sender_pattern::SenderPattern,
};

/// Inbound email pipeline request: extract attachments from incoming emails and land to S3.
/// Transport-agnostic — the `source` config determines how emails are received (IMAP, SMTP, etc.)
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CreateInboundEmailPipelineRequest {
    /// Optional allowlist of sender patterns. When non-empty, only emails whose
    /// `From` address matches at least one pattern are processed; all others are
    /// skipped and marked as seen without uploading attachments.
    pub allowed_senders: Option<Vec<SenderPattern>>,

    pub decision: Option<DecideStepConfig>,

    pub destination: InboundEmailDestinationConfig,

    pub extraction: Option<InboundEmailExtractionConfig>,

    pub pipeline: PipelineMetadata,

    pub security: Option<InboundEmailSecurityConfig>,

    pub source: InboundEmailSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateInboundEmailPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<InboundEmailDestinationConfig>,
        pipeline: PipelineMetadata,
        source: impl Into<InboundEmailSourceConfig>,
    ) -> Self {
        Self {
            allowed_senders: None,
            decision: None,
            destination: destination.into(),
            extraction: None,
            pipeline,
            security: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CreateInboundEmailPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowed_senders")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.required("destination")?;
        let field_3 = fields.optional("extraction")?;
        let field_4 = fields.required("pipeline")?;
        let field_5 = fields.optional("security")?;
        let field_6 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_senders: field_0,
            decision: field_1,
            destination: field_2,
            extraction: field_3,
            pipeline: field_4,
            security: field_5,
            source: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateInboundEmailPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowed_senders", &self.allowed_senders)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "extraction", &self.extraction)?;
        out.put("pipeline", &self.pipeline)?;
        crate::models::codec::put_some(out, "security", &self.security)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateInboundEmailPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateInboundEmailPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
