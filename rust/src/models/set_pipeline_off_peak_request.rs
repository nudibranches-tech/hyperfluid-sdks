// this file is @generated
use super::off_peak_mode::OffPeakMode;

/// Request body for PUT /organizations/{org_id}/pipelines/{pipeline_id}/off-peak
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetPipelineOffPeakRequest {
    pub off_peak: Option<Option<OffPeakMode>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetPipelineOffPeakRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            off_peak: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `off_peak`.
    #[must_use]
    pub fn off_peak(mut self, off_peak: impl Into<OffPeakMode>) -> Self {
        self.off_peak = Some(Some(off_peak.into()));
        self
    }

    /// Sends `off_peak` as `null`, clearing it.
    #[must_use]
    pub fn clear_off_peak(mut self) -> Self {
        self.off_peak = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetPipelineOffPeakRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("off_peak")?;
        let rest = fields.rest()?;
        Ok(Self {
            off_peak: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetPipelineOffPeakRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "off_peak", &self.off_peak)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetPipelineOffPeakRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetPipelineOffPeakRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
