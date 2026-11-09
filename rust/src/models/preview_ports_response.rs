// this file is @generated
use super::{preview_port::PreviewPort, skipped_preview_port::SkippedPreviewPort};

/// Declared ports first, in their configured order, then detected-only ports
/// ascending. The picker defaults to the first entry, so this ordering is part
/// of the contract.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewPortsResponse {
    pub ports: Vec<PreviewPort>,

    pub skipped: Vec<SkippedPreviewPort>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewPortsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(ports: Vec<PreviewPort>, skipped: Vec<SkippedPreviewPort>) -> Self {
        Self {
            ports,
            skipped,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewPortsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ports")?;
        let field_1 = fields.required("skipped")?;
        let rest = fields.rest()?;
        Ok(Self {
            ports: field_0,
            skipped: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewPortsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ports", &self.ports)?;
        out.put("skipped", &self.skipped)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewPortsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewPortsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
