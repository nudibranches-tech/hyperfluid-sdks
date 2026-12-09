// this file is @generated
use super::{fact_origin::FactOrigin, link_kind::LinkKind};

/// An arrow of the diagram.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArchLink {
    pub declared_in: FactOrigin,

    /// A part's slug, or `users`.
    pub from: String,

    pub kind: LinkKind,

    /// `:8000`, a version range.
    pub label: Option<String>,

    /// `uses` another product's Interface: that product.
    pub product: Option<String>,

    /// A part's slug, a database's or resource's id, or an Interface's key.
    pub to: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArchLink {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        declared_in: FactOrigin,
        from: impl Into<String>,
        kind: impl Into<LinkKind>,
        to: impl Into<String>,
    ) -> Self {
        Self {
            declared_in,
            from: from.into(),
            kind: kind.into(),
            label: None,
            product: None,
            to: to.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArchLink {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("declared_in")?;
        let field_1 = fields.required("from")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.optional("label")?;
        let field_4 = fields.optional("product")?;
        let field_5 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            declared_in: field_0,
            from: field_1,
            kind: field_2,
            label: field_3,
            product: field_4,
            to: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArchLink {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("declared_in", &self.declared_in)?;
        out.put("from", &self.from)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "label", &self.label)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArchLink {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArchLink {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
