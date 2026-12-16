// this file is @generated
use super::change_ref::ChangeRef;

/// An Apply Change, by number, with the version it writes.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StyleApplyRef {
    pub change: ChangeRef,

    pub version: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StyleApplyRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(change: ChangeRef, version: i32) -> Self {
        Self {
            change,
            version,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StyleApplyRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("change")?;
        let field_1 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            change: field_0,
            version: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StyleApplyRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("change", &self.change)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StyleApplyRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StyleApplyRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
