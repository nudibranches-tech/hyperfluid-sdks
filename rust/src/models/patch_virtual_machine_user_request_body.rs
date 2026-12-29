// this file is @generated

/// PATCH body of a guest user: its console metadata only.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct PatchVirtualMachineUserRequestBody {
    /// Replacement tag list, under the platform tag rule. A tag already stored
    /// on the user is accepted as it is. Absent leaves the tags unchanged; an
    /// empty array clears them.
    pub tags: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PatchVirtualMachineUserRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            tags: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `tags`.
    #[must_use]
    pub fn tags(mut self, tags: impl Into<Vec<String>>) -> Self {
        self.tags = Some(Some(tags.into()));
        self
    }

    /// Sends `tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_tags(mut self) -> Self {
        self.tags = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PatchVirtualMachineUserRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("tags")?;
        let rest = fields.rest()?;
        Ok(Self {
            tags: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PatchVirtualMachineUserRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "tags", &self.tags)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PatchVirtualMachineUserRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PatchVirtualMachineUserRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
