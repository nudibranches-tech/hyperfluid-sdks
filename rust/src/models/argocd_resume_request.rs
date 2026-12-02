// this file is @generated

/// Turns auto-sync back on.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct ArgocdResumeRequest {
    /// Also put back the revision Hyperfluid replaced, in the same change.
    /// Refused when Hyperfluid holds no revision change on the application, or
    /// when the application tracks something Hyperfluid did not write.
    pub restore_original_revision: Option<bool>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdResumeRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            restore_original_revision: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `restore_original_revision`.
    #[must_use]
    pub fn restore_original_revision(mut self, restore_original_revision: impl Into<bool>) -> Self {
        self.restore_original_revision = Some(restore_original_revision.into());
        self
    }
}

impl crate::models::codec::Decode for ArgocdResumeRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("restore_original_revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            restore_original_revision: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdResumeRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(
            out,
            "restore_original_revision",
            &self.restore_original_revision,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdResumeRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdResumeRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
