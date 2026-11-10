// this file is @generated

/// Stamped with `source=pipeline`. Deleting is legit (one-shot
/// imports, cleanup after a bad run) but should be explicit —
/// `name` carries whichever pipeline identifier the operator wrote.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct CrdOwnerPipelineVariant {
    pub kind: String,

    pub name: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CrdOwnerPipelineVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            kind: "pipeline".into(),
            name: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for CrdOwnerPipelineVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.optional("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CrdOwnerPipelineVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CrdOwnerPipelineVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CrdOwnerPipelineVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `kind` to `pipeline`.
impl Default for CrdOwnerPipelineVariant {
    fn default() -> Self {
        Self {
            kind: "pipeline".into(),
            name: Default::default(),
            extra: serde_json::Map::new(),
        }
    }
}
