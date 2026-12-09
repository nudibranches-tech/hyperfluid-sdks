// this file is @generated
use super::{change_line::ChangeLine, delta_op::DeltaOp};

/// One step of an item's history: the Spec version that added, rewrote or removed it, the Change
/// that made that version, who applied it and when (UX revision P1-2).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemStep {
    pub at: chrono::DateTime<chrono::Utc>,

    pub by: Option<uuid::Uuid>,

    pub change: Option<ChangeLine>,

    pub op: DeltaOp,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemStep {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(at: chrono::DateTime<chrono::Utc>, op: impl Into<DeltaOp>, version: i32) -> Self {
        Self {
            at,
            by: None,
            change: None,
            op: op.into(),
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemStep {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.optional("change")?;
        let field_3 = fields.required("op")?;
        let field_4 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            change: field_2,
            op: field_3,
            version: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemStep {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        crate::models::codec::put_some(out, "change", &self.change)?;
        out.put("op", &self.op)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemStep {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemStep {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
