// this file is @generated
use super::{
    edge_spec::EdgeSpec, functional_spec::FunctionalSpec, infra_spec::InfraSpec,
    product_spec::ProductSpec, technical_spec::TechnicalSpec,
};

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct Spec {
    pub edges: Option<EdgeSpec>,

    pub functional: Option<FunctionalSpec>,

    pub infra: Option<InfraSpec>,

    pub product: Option<ProductSpec>,

    pub technical: Option<TechnicalSpec>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Spec {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            edges: None,
            functional: None,
            infra: None,
            product: None,
            technical: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Spec {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("edges")?;
        let field_1 = fields.optional("functional")?;
        let field_2 = fields.optional("infra")?;
        let field_3 = fields.optional("product")?;
        let field_4 = fields.optional("technical")?;
        let rest = fields.rest()?;
        Ok(Self {
            edges: field_0,
            functional: field_1,
            infra: field_2,
            product: field_3,
            technical: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Spec {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "edges", &self.edges)?;
        crate::models::codec::put_some(out, "functional", &self.functional)?;
        crate::models::codec::put_some(out, "infra", &self.infra)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        crate::models::codec::put_some(out, "technical", &self.technical)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Spec {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Spec {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
