// this file is @generated
use super::{delta_op::DeltaOp, ygg_resource_kind::YggResourceKind};

/// A resource the version adds, removes, or whose model now resolves to another one.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ResourceChange {
    /// A model served by an outside provider.
    pub external: Option<bool>,

    pub id: String,

    pub kind: YggResourceKind,

    /// The model it resolves to with the organization's offer.
    pub model: Option<String>,

    /// The monthly ceiling of a model's key in Production, in credits; absent for anything else.
    pub monthly_credits: Option<i64>,

    pub op: DeltaOp,

    /// What a model is for (`chat`, `ocr`...).
    pub purpose: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ResourceChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        kind: impl Into<YggResourceKind>,
        op: impl Into<DeltaOp>,
    ) -> Self {
        Self {
            external: None,
            id: id.into(),
            kind: kind.into(),
            model: None,
            monthly_credits: None,
            op: op.into(),
            purpose: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ResourceChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("external")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.optional("model")?;
        let field_4 = fields.optional("monthly_credits")?;
        let field_5 = fields.required("op")?;
        let field_6 = fields.optional("purpose")?;
        let rest = fields.rest()?;
        Ok(Self {
            external: field_0,
            id: field_1,
            kind: field_2,
            model: field_3,
            monthly_credits: field_4,
            op: field_5,
            purpose: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ResourceChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "external", &self.external)?;
        out.put("id", &self.id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "model", &self.model)?;
        crate::models::codec::put_some(out, "monthly_credits", &self.monthly_credits)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "purpose", &self.purpose)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ResourceChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ResourceChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
