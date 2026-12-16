// this file is @generated

#[derive(Clone, Debug, PartialEq)]
pub struct SetStyleEditors {
    pub group_id: Option<Option<uuid::Uuid>>,

    pub revision: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetStyleEditors {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(revision: i32) -> Self {
        Self {
            group_id: None,
            revision,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `group_id`.
    #[must_use]
    pub fn group_id(mut self, group_id: impl Into<uuid::Uuid>) -> Self {
        self.group_id = Some(Some(group_id.into()));
        self
    }

    /// Sends `group_id` as `null`, clearing it.
    #[must_use]
    pub fn clear_group_id(mut self) -> Self {
        self.group_id = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetStyleEditors {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("group_id")?;
        let field_1 = fields.required("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            group_id: field_0,
            revision: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetStyleEditors {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "group_id", &self.group_id)?;
        out.put("revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetStyleEditors {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetStyleEditors {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
