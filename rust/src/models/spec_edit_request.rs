// this file is @generated
use super::item_edit::ItemEdit;

/// Edits of the Spec, into a draft.
#[derive(Clone, Debug, PartialEq)]
pub struct SpecEditRequest {
    /// The Change to write into ("Add to C-n"). Absent: the caller's current draft, created by the
    /// first edit.
    pub change_id: Option<Option<uuid::Uuid>>,

    pub edits: Vec<ItemEdit>,

    /// Start a new draft for these edits ("New change").
    pub new_change: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SpecEditRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edits: Vec<ItemEdit>) -> Self {
        Self {
            change_id: None,
            edits,
            new_change: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `change_id`.
    #[must_use]
    pub fn change_id(mut self, change_id: impl Into<uuid::Uuid>) -> Self {
        self.change_id = Some(Some(change_id.into()));
        self
    }

    /// Sends `change_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_change_id(mut self) -> Self {
        self.change_id = Some(None);
        self
    }

    /// Sets `new_change`.
    #[must_use]
    pub fn new_change(mut self, new_change: impl Into<bool>) -> Self {
        self.new_change = Some(new_change.into());
        self
    }
}

impl crate::models::codec::Decode for SpecEditRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("change_id")?;
        let field_1 = fields.required("edits")?;
        let field_2 = fields.optional("new_change")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            edits: field_1,
            new_change: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SpecEditRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        out.put("edits", &self.edits)?;
        crate::models::codec::put_some(out, "new_change", &self.new_change)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SpecEditRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SpecEditRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
