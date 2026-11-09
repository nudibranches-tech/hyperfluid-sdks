// this file is @generated

/// No ownership markers at all — legacy CRD or created by a tool we
/// don't recognize.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CrdOwnerUnknownVariant {
    pub kind: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerUnknownVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CrdOwnerUnknownVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CrdOwnerUnknownVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CrdOwnerUnknownVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CrdOwnerUnknownVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `unknown`.
impl Default for CrdOwnerUnknownVariant {
    fn default() -> Self {
        Self {
            kind: "unknown".into(),
            extra: serde_json::Map::new(),
        }
    }
}
