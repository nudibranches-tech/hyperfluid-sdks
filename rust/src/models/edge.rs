// this file is @generated
use super::edge_type::EdgeType;

/// A link from a part: it provides an Interface, uses one, or stores data in a Resource.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Edge {
    /// The node path of the part the edge starts from (`shop/web`).
    pub from: String,

    /// `uses` only: the product that provides the Interface, when it is another one.
    pub product: Option<String>,

    /// `uses` only: the versions of the Interface the part accepts (a semver requirement).
    pub range: Option<String>,

    /// An interface key (`batches/v1`) or a resource id.
    pub to: String,

    pub r#type: EdgeType,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Edge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: impl Into<String>,
        to: impl Into<String>,
        r#type: impl Into<EdgeType>,
    ) -> Self {
        Self {
            from: from.into(),
            product: None,
            range: None,
            to: to.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Edge {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.optional("product")?;
        let field_2 = fields.optional("range")?;
        let field_3 = fields.required("to")?;
        let field_4 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            product: field_1,
            range: field_2,
            to: field_3,
            r#type: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Edge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        crate::models::codec::put_some(out, "range", &self.range)?;
        out.put("to", &self.to)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Edge {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Edge {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
