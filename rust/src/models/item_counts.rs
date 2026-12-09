// this file is @generated

/// How many Spec items the version adds, rewrites and removes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ItemCounts {
    pub added: i32,

    pub modified: i32,

    pub removed: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ItemCounts {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(added: i32, modified: i32, removed: i32) -> Self {
        Self {
            added,
            modified,
            removed,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ItemCounts {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("added")?;
        let field_1 = fields.required("modified")?;
        let field_2 = fields.required("removed")?;
        let rest = fields.rest()?;
        Ok(Self {
            added: field_0,
            modified: field_1,
            removed: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ItemCounts {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("added", &self.added)?;
        out.put("modified", &self.modified)?;
        out.put("removed", &self.removed)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ItemCounts {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ItemCounts {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
