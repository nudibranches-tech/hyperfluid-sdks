// this file is @generated

/// Metric names an app exposes on its own `spec.metrics` endpoint.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CustomMetricNamesResponse {
    /// Names with at least one sample in the range, sorted.
    pub names: Vec<String>,

    pub range: String,

    pub resource_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CustomMetricNamesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        names: Vec<String>,
        range: impl Into<String>,
        resource_id: impl Into<String>,
    ) -> Self {
        Self {
            names,
            range: range.into(),
            resource_id: resource_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CustomMetricNamesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("names")?;
        let field_1 = fields.required("range")?;
        let field_2 = fields.required("resource_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            names: field_0,
            range: field_1,
            resource_id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CustomMetricNamesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("names", &self.names)?;
        out.put("range", &self.range)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CustomMetricNamesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CustomMetricNamesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
