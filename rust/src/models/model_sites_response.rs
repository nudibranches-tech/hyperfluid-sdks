// this file is @generated
use super::model_site_view::ModelSiteView;

/// The organization's own certifications are not an input: the response only
/// ever reports what the platform asserted on a site.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ModelSitesResponse {
    pub model: String,

    pub sites: Vec<ModelSiteView>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ModelSitesResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(model: impl Into<String>, sites: Vec<ModelSiteView>) -> Self {
        Self {
            model: model.into(),
            sites,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ModelSitesResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("model")?;
        let field_1 = fields.required("sites")?;
        let rest = fields.rest()?;
        Ok(Self {
            model: field_0,
            sites: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ModelSitesResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("model", &self.model)?;
        out.put("sites", &self.sites)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ModelSitesResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ModelSitesResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
