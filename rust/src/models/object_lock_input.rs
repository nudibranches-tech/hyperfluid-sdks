// this file is @generated
use super::default_retention_input::DefaultRetentionInput;

/// Object Lock at creation. Present: the bucket is created locked, forever,
/// with versioning enabled.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ObjectLockInput {
    pub default_retention: Option<Option<DefaultRetentionInput>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ObjectLockInput {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            default_retention: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `default_retention`.
    #[must_use]
    pub fn default_retention(
        mut self,
        default_retention: impl Into<DefaultRetentionInput>,
    ) -> Self {
        self.default_retention = Some(Some(default_retention.into()));
        self
    }

    /// Sends `default_retention` as `null`, clearing it.
    #[must_use]
    pub fn clear_default_retention(mut self) -> Self {
        self.default_retention = Some(None);
        self
    }
}

impl crate::models::codec::Decode for ObjectLockInput {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("default_retention")?;
        let rest = fields.rest()?;
        Ok(Self {
            default_retention: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ObjectLockInput {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "default_retention", &self.default_retention)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ObjectLockInput {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ObjectLockInput {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
