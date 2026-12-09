// this file is @generated
use super::delta_op::DeltaOp;

#[derive(Clone, Debug, PartialEq)]
pub struct TouchedItem {
    pub hash_after: Option<String>,

    pub hash_before: Option<String>,

    pub key: String,

    pub op: DeltaOp,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl TouchedItem {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(key: impl Into<String>, op: impl Into<DeltaOp>) -> Self {
        Self {
            hash_after: None,
            hash_before: None,
            key: key.into(),
            op: op.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `hash_after`.
    #[must_use]
    pub fn hash_after(mut self, hash_after: impl Into<String>) -> Self {
        self.hash_after = Some(hash_after.into());
        self
    }

    /// Sets `hash_before`.
    #[must_use]
    pub fn hash_before(mut self, hash_before: impl Into<String>) -> Self {
        self.hash_before = Some(hash_before.into());
        self
    }
}

impl crate::models::codec::Decode for TouchedItem {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("hash_after")?;
        let field_1 = fields.optional("hash_before")?;
        let field_2 = fields.required("key")?;
        let field_3 = fields.required("op")?;
        let rest = fields.rest()?;
        Ok(Self {
            hash_after: field_0,
            hash_before: field_1,
            key: field_2,
            op: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for TouchedItem {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "hash_after", &self.hash_after)?;
        crate::models::codec::put_some(out, "hash_before", &self.hash_before)?;
        out.put("key", &self.key)?;
        out.put("op", &self.op)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for TouchedItem {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for TouchedItem {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
