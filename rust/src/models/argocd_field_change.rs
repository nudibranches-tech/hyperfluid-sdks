// this file is @generated

/// One field that differs between the live resource and Git.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdFieldChange {
    pub desired: Option<String>,

    /// Only for Hyperfluid kinds; at most 200 characters.
    pub live: Option<String>,

    /// Sanitized path segments (at most 100 characters, 32 deep), never a
    /// joined string.
    pub path_segments: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdFieldChange {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(path_segments: Vec<String>) -> Self {
        Self {
            desired: None,
            live: None,
            path_segments,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdFieldChange {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("desired")?;
        let field_1 = fields.optional("live")?;
        let field_2 = fields.required("path_segments")?;
        let rest = fields.rest()?;
        Ok(Self {
            desired: field_0,
            live: field_1,
            path_segments: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdFieldChange {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "desired", &self.desired)?;
        crate::models::codec::put_some(out, "live", &self.live)?;
        out.put("path_segments", &self.path_segments)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdFieldChange {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdFieldChange {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
