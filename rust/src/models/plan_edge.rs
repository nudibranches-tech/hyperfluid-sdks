// this file is @generated
use super::{delta_op::DeltaOp, edge_type::EdgeType};

/// An edge the Change adds, removes or modifies.
#[derive(Clone, Debug, PartialEq)]
pub struct PlanEdge {
    pub from: String,

    pub op: DeltaOp,

    pub product: Option<String>,

    pub range: Option<String>,

    pub to: String,

    pub r#type: EdgeType,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlanEdge {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: impl Into<String>,
        op: impl Into<DeltaOp>,
        to: impl Into<String>,
        r#type: impl Into<EdgeType>,
    ) -> Self {
        Self {
            from: from.into(),
            op: op.into(),
            product: None,
            range: None,
            to: to.into(),
            r#type: r#type.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `product`.
    #[must_use]
    pub fn product(mut self, product: impl Into<String>) -> Self {
        self.product = Some(product.into());
        self
    }

    /// Sets `range`.
    #[must_use]
    pub fn range(mut self, range: impl Into<String>) -> Self {
        self.range = Some(range.into());
        self
    }
}

impl crate::models::codec::Decode for PlanEdge {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("op")?;
        let field_2 = fields.optional("product")?;
        let field_3 = fields.optional("range")?;
        let field_4 = fields.required("to")?;
        let field_5 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            op: field_1,
            product: field_2,
            range: field_3,
            to: field_4,
            r#type: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlanEdge {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "product", &self.product)?;
        crate::models::codec::put_some(out, "range", &self.range)?;
        out.put("to", &self.to)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlanEdge {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlanEdge {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
