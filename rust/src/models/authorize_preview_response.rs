// this file is @generated

/// What the caller must do next to hold a usable preview capability.
#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct AuthorizePreviewResponse {
    /// `null` when previews live one label under the console host: the response
    /// already carries the capability cookie, scoped to the console host, and
    /// the browser sends it to the preview subdomain on its own.
    ///
    /// Non-null when the platform pins previews to a parent of their own. The
    /// console origin cannot then set a cookie the preview host would receive,
    /// so the capability is handed over instead: load this URL once (a
    /// `fetch` is enough — nothing needs to be read from the response) and the
    /// preview host answers with a **host-only** cookie. It is
    /// protocol-relative (`//host/path`), because the console cannot see the
    /// browser-facing scheme through the proxy chain; resolve it against the
    /// document.
    ///
    /// Short-lived by design — spend it immediately.
    pub handoff_url: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AuthorizePreviewResponse {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            handoff_url: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AuthorizePreviewResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("handoff_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            handoff_url: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AuthorizePreviewResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "handoff_url", &self.handoff_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AuthorizePreviewResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AuthorizePreviewResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
