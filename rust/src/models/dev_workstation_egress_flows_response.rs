// this file is @generated
use super::egress_flow_summary_dto::EgressFlowSummaryDto;

/// Aggregated egress flows for a workstation pod. Best-effort: Hubble
/// Relay's ring buffer, not a complete historical record — see the module doc.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationEgressFlowsResponse {
    pub flows: Vec<EgressFlowSummaryDto>,

    /// Effective lookback window this response covers, in seconds.
    pub window_secs: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationEgressFlowsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(flows: Vec<EgressFlowSummaryDto>, window_secs: i64) -> Self {
        Self {
            flows,
            window_secs,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationEgressFlowsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("flows")?;
        let field_1 = fields.required("window_secs")?;
        let rest = fields.rest()?;
        Ok(Self {
            flows: field_0,
            window_secs: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationEgressFlowsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("flows", &self.flows)?;
        out.put("window_secs", &self.window_secs)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationEgressFlowsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationEgressFlowsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
