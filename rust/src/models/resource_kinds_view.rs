// this file is @generated
use super::{offered_model_view::OfferedModelView, resource_kind_view::ResourceKindView};

/// What a product's Spec may declare as resources, as the organization offers it now.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceKindsView {
    pub kinds: Vec<ResourceKindView>,

    /// The models a `model` resource may name.
    pub models: Vec<OfferedModelView>,

    /// What every resource name of the product starts with (`ygg-<product>-`).
    pub name_prefix: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceKindsView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kinds: Vec<ResourceKindView>,
        models: Vec<OfferedModelView>,
        name_prefix: impl Into<String>,
    ) -> Self {
        Self {
            kinds,
            models,
            name_prefix: name_prefix.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceKindsView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kinds")?;
        let field_1 = fields.required("models")?;
        let field_2 = fields.required("name_prefix")?;
        let rest = fields.rest()?;
        Ok(Self {
            kinds: field_0,
            models: field_1,
            name_prefix: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceKindsView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kinds", &self.kinds)?;
        out.put("models", &self.models)?;
        out.put("name_prefix", &self.name_prefix)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceKindsView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceKindsView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
