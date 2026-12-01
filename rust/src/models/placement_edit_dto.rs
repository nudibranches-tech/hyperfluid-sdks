// this file is @generated

/// `placement` in a workload's patch body.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct PlacementEditDto {
    /// The placement group to move to at the next restart; `shared-pool` for
    /// the shared pool. `null` (or blank) goes back to the defaults.
    pub group: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementEditDto {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            group: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `group`.
    #[must_use]
    pub fn group(mut self, group: impl Into<String>) -> Self {
        self.group = Some(Some(group.into()));
        self
    }

    /// Sends `group` as `null`, clearing it.
    #[must_use]
    pub fn clear_group(mut self) -> Self {
        self.group = Some(None);
        self
    }
}

impl crate::models::codec::Decode for PlacementEditDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("group")?;
        let rest = fields.rest()?;
        Ok(Self {
            group: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlacementEditDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "group", &self.group)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementEditDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementEditDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
