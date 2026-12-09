// this file is @generated
use super::delta_op::DeltaOp;

/// A screen the version adds, rewrites or removes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ScreenChange {
    /// The item key, for a link to it.
    pub key: String,

    pub op: DeltaOp,

    pub title: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ScreenChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, op: impl Into<DeltaOp>, title: impl Into<String>) -> Self {
        Self {
            key: key.into(),
            op: op.into(),
            title: title.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ScreenChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("key")?;
        let field_1 = fields.required("op")?;
        let field_2 = fields.required("title")?;
        let rest = fields.rest()?;
        Ok(Self {
            key: field_0,
            op: field_1,
            title: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ScreenChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("key", &self.key)?;
        out.put("op", &self.op)?;
        out.put("title", &self.title)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ScreenChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ScreenChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
