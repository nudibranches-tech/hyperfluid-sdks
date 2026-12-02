// this file is @generated
use super::{
    argocd_application_summary::ArgocdApplicationSummary,
    argocd_connection_summary::ArgocdConnectionSummary, argocd_counters::ArgocdCounters,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdApplicationListResponse {
    pub connection: ArgocdConnectionSummary,

    pub counters: ArgocdCounters,

    pub items: Vec<ArgocdApplicationSummary>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdApplicationListResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        connection: ArgocdConnectionSummary,
        counters: ArgocdCounters,
        items: Vec<ArgocdApplicationSummary>,
    ) -> Self {
        Self {
            connection,
            counters,
            items,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdApplicationListResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("connection")?;
        let field_1 = fields.required("counters")?;
        let field_2 = fields.required("items")?;
        let rest = fields.rest()?;
        Ok(Self {
            connection: field_0,
            counters: field_1,
            items: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdApplicationListResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("connection", &self.connection)?;
        out.put("counters", &self.counters)?;
        out.put("items", &self.items)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdApplicationListResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdApplicationListResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
