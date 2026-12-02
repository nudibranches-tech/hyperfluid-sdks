// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdRevisionOverride {
    pub applied: String,

    pub at: chrono::DateTime<chrono::Utc>,

    pub by_name: String,

    pub original: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdRevisionOverride {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        applied: impl Into<String>,
        at: chrono::DateTime<chrono::Utc>,
        by_name: impl Into<String>,
        original: impl Into<String>,
    ) -> Self {
        Self {
            applied: applied.into(),
            at,
            by_name: by_name.into(),
            original: original.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdRevisionOverride {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("applied")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.required("by_name")?;
        let field_3 = fields.required("original")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied: field_0,
            at: field_1,
            by_name: field_2,
            original: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdRevisionOverride {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("applied", &self.applied)?;
        out.put("at", &self.at)?;
        out.put("by_name", &self.by_name)?;
        out.put("original", &self.original)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdRevisionOverride {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdRevisionOverride {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
