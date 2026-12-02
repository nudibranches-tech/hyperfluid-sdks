// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HelmConversionRenderResponse {
    pub chart_name: String,

    pub chart_version: String,

    pub objects: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HelmConversionRenderResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        chart_name: impl Into<String>,
        chart_version: impl Into<String>,
        objects: i64,
    ) -> Self {
        Self {
            chart_name: chart_name.into(),
            chart_version: chart_version.into(),
            objects,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HelmConversionRenderResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("chart_name")?;
        let field_1 = fields.required("chart_version")?;
        let field_2 = fields.required("objects")?;
        let rest = fields.rest()?;
        Ok(Self {
            chart_name: field_0,
            chart_version: field_1,
            objects: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HelmConversionRenderResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("chart_name", &self.chart_name)?;
        out.put("chart_version", &self.chart_version)?;
        out.put("objects", &self.objects)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HelmConversionRenderResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HelmConversionRenderResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
