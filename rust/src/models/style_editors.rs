// this file is @generated

/// The team that edits the Style besides the catalog admins.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct StyleEditors {
    pub group_id: Option<uuid::Uuid>,

    pub group_name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleEditors {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            group_id: None,
            group_name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleEditors {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("group_id")?;
        let field_1 = fields.optional("group_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_id: field_0,
            group_name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleEditors {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "group_id", &self.group_id)?;
        crate::models::codec::put_some(out, "group_name", &self.group_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleEditors {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleEditors {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
