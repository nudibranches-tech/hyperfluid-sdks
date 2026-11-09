// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct SyncImageSourceRequest {
    /// Deploy the highest matching tag even when it is lower than the running
    /// one: the explicit click a downgrade needs.
    pub allow_downgrade: Option<Option<bool>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SyncImageSourceRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            allow_downgrade: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `allow_downgrade`.
    #[must_use]
    pub fn allow_downgrade(mut self, allow_downgrade: impl Into<bool>) -> Self {
        self.allow_downgrade = Some(Some(allow_downgrade.into()));
        self
    }

    /// Sends `allow_downgrade` as `null`, clearing it.
    #[must_use]
    pub fn clear_allow_downgrade(mut self) -> Self {
        self.allow_downgrade = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SyncImageSourceRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("allow_downgrade")?;
        let rest = fields.rest()?;
        Ok(Self {
            allow_downgrade: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SyncImageSourceRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "allow_downgrade", &self.allow_downgrade)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SyncImageSourceRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SyncImageSourceRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
