// this file is @generated
use super::{draft_spec::DraftSpec, resource::Resource};

/// A drafted Spec, before anything is written. With `product_id`, it is compared with what that
/// product's Production runs and exposes the parts that product's `main` exposes; without, it
/// is a first version on the default template, exposing that template's `web` parts.
#[derive(Clone, Debug, PartialEq)]
pub struct EvaluateRulesRequestDraftVariant {
    pub from: String,

    pub product_id: Option<Option<uuid::Uuid>>,

    /// The resources the version needs beside those its `spec.versions` say they need.
    pub resources: Option<Vec<Resource>>,

    pub spec: DraftSpec,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EvaluateRulesRequestDraftVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(spec: DraftSpec) -> Self {
        Self {
            from: "draft".into(),
            product_id: None,
            resources: None,
            spec,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `product_id`.
    #[must_use]
    pub fn product_id(mut self, product_id: impl Into<uuid::Uuid>) -> Self {
        self.product_id = Some(Some(product_id.into()));
        self
    }

    /// Sends `product_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_product_id(mut self) -> Self {
        self.product_id = Some(None);
        self
    }

    /// Sets `resources`.
    #[must_use]
    pub fn resources(mut self, resources: impl Into<Vec<Resource>>) -> Self {
        self.resources = Some(resources.into());
        self
    }
}

impl crate::models::codec::Decode for EvaluateRulesRequestDraftVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.nullable("product_id")?;
        let field_2 = fields.optional("resources")?;
        let field_3 = fields.required("spec")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            product_id: field_1,
            resources: field_2,
            spec: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EvaluateRulesRequestDraftVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        crate::models::codec::put_some(out, "product_id", &self.product_id)?;
        crate::models::codec::put_some(out, "resources", &self.resources)?;
        out.put("spec", &self.spec)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EvaluateRulesRequestDraftVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EvaluateRulesRequestDraftVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
