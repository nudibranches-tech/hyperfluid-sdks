// this file is @generated
use super::{item_delta::ItemDelta, item_edit::ItemEdit};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ProposedEditView {
    pub delta: Option<ItemDelta>,

    pub edit: ItemEdit,

    pub id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ProposedEditView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edit: ItemEdit, id: impl Into<String>) -> Self {
        Self {
            delta: None,
            edit,
            id: id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ProposedEditView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("delta")?;
        let field_1 = fields.required("edit")?;
        let field_2 = fields.required("id")?;
        let rest = fields.rest()?;
        Ok(Self {
            delta: field_0,
            edit: field_1,
            id: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ProposedEditView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "delta", &self.delta)?;
        out.put("edit", &self.edit)?;
        out.put("id", &self.id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ProposedEditView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ProposedEditView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
