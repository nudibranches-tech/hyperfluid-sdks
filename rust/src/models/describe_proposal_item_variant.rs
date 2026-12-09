// this file is @generated
use super::item_edit::ItemEdit;

/// A Spec item, written like a person's edit.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DescribeProposalItemVariant {
    pub edit: ItemEdit,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DescribeProposalItemVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(edit: ItemEdit) -> Self {
        Self {
            edit,
            r#type: "item".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DescribeProposalItemVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("edit")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            edit: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DescribeProposalItemVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("edit", &self.edit)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DescribeProposalItemVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DescribeProposalItemVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
