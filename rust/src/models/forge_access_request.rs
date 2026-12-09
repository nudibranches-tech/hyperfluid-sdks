// this file is @generated

/// What "Open in forge" opens.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ForgeAccessRequest {
    /// A Change of the product: its request to merge, or its branch while it has none. The
    /// repository when absent.
    pub change_id: Option<Option<uuid::Uuid>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ForgeAccessRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            change_id: None,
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
}

impl crate::models::codec::Decode for ForgeAccessRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("change_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            change_id: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ForgeAccessRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "change_id", &self.change_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ForgeAccessRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ForgeAccessRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
