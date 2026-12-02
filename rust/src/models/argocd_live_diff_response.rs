// this file is @generated
use super::argocd_resource_diff::ArgocdResourceDiff;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdLiveDiffResponse {
    pub items: Vec<ArgocdResourceDiff>,

    /// Some resources or changes were left out to stay within the budget.
    pub truncated: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdLiveDiffResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(items: Vec<ArgocdResourceDiff>, truncated: bool) -> Self {
        Self {
            items,
            truncated,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdLiveDiffResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("items")?;
        let field_1 = fields.required("truncated")?;
        let rest = fields.rest()?;
        Ok(Self {
            items: field_0,
            truncated: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdLiveDiffResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("items", &self.items)?;
        out.put("truncated", &self.truncated)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdLiveDiffResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdLiveDiffResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
