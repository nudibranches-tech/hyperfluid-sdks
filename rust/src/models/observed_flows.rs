// this file is @generated
use super::observed_flow::ObservedFlow;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ObservedFlows {
    /// `false` when Hubble metrics are absent (Cilium not installed, or the
    /// dev cluster's Hubble metrics aren't scraped) — the UI degrades to
    /// "not available" rather than showing an empty (and misleadingly
    /// reassuring) flow list.
    pub available: bool,

    pub flows: Vec<ObservedFlow>,

    pub window: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObservedFlows {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(available: bool, flows: Vec<ObservedFlow>, window: impl Into<String>) -> Self {
        Self {
            available,
            flows,
            window: window.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ObservedFlows {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("available")?;
        let field_1 = fields.required("flows")?;
        let field_2 = fields.required("window")?;
        let rest = fields.rest()?;
        Ok(Self {
            available: field_0,
            flows: field_1,
            window: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObservedFlows {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("available", &self.available)?;
        out.put("flows", &self.flows)?;
        out.put("window", &self.window)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObservedFlows {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObservedFlows {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
