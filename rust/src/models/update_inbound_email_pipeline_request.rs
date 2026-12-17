// this file is @generated
use super::{
    decide_step_config::DecideStepConfig,
    inbound_email_destination_config::InboundEmailDestinationConfig,
    inbound_email_extraction_config::InboundEmailExtractionConfig,
    inbound_email_security_config::InboundEmailSecurityConfig, sender_pattern::SenderPattern,
    update_inbound_email_source_config::UpdateInboundEmailSourceConfig,
};

/// Edit an inbound email connector.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UpdateInboundEmailPipelineRequest {
    pub allowed_senders: Option<Vec<SenderPattern>>,

    pub decision: Option<DecideStepConfig>,

    pub destination: InboundEmailDestinationConfig,

    pub extraction: Option<InboundEmailExtractionConfig>,

    pub schedule: Option<String>,

    pub security: Option<InboundEmailSecurityConfig>,

    pub source: UpdateInboundEmailSourceConfig,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UpdateInboundEmailPipelineRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        destination: impl Into<InboundEmailDestinationConfig>,
        source: impl Into<UpdateInboundEmailSourceConfig>,
    ) -> Self {
        Self {
            allowed_senders: None,
            decision: None,
            destination: destination.into(),
            extraction: None,
            schedule: None,
            security: None,
            source: source.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UpdateInboundEmailPipelineRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("allowed_senders")?;
        let field_1 = fields.optional("decision")?;
        let field_2 = fields.required("destination")?;
        let field_3 = fields.optional("extraction")?;
        let field_4 = fields.optional("schedule")?;
        let field_5 = fields.optional("security")?;
        let field_6 = fields.required("source")?;
        let rest = fields.rest()?;
        Ok(Self {
            allowed_senders: field_0,
            decision: field_1,
            destination: field_2,
            extraction: field_3,
            schedule: field_4,
            security: field_5,
            source: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UpdateInboundEmailPipelineRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allowed_senders", &self.allowed_senders)?;
        crate::models::codec::put_some(out, "decision", &self.decision)?;
        out.put("destination", &self.destination)?;
        crate::models::codec::put_some(out, "extraction", &self.extraction)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::put_some(out, "security", &self.security)?;
        out.put("source", &self.source)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UpdateInboundEmailPipelineRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UpdateInboundEmailPipelineRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
