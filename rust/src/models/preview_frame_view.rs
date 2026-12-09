// this file is @generated

/// What the Preview's app answers about being framed: the page frames it unless these refuse.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PreviewFrameView {
    pub checked_at: chrono::DateTime<chrono::Utc>,

    /// Why it could not be asked.
    pub error: Option<String>,

    /// The `frame-ancestors` directive of its `Content-Security-Policy`, as sent.
    pub frame_ancestors: Option<String>,

    /// The status `GET /` answered with; absent when it was not asked or not reached.
    pub status: Option<i32>,

    /// The Preview's address, when it runs.
    pub url: Option<String>,

    /// The `X-Frame-Options` header, as sent.
    pub x_frame_options: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PreviewFrameView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(checked_at: chrono::DateTime<chrono::Utc>) -> Self {
        Self {
            checked_at,
            error: None,
            frame_ancestors: None,
            status: None,
            url: None,
            x_frame_options: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PreviewFrameView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("checked_at")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.optional("frame_ancestors")?;
        let field_3 = fields.optional("status")?;
        let field_4 = fields.optional("url")?;
        let field_5 = fields.optional("x_frame_options")?;
        let rest = fields.rest()?;
        Ok(Self {
            checked_at: field_0,
            error: field_1,
            frame_ancestors: field_2,
            status: field_3,
            url: field_4,
            x_frame_options: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PreviewFrameView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("checked_at", &self.checked_at)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "frame_ancestors", &self.frame_ancestors)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::put_some(out, "x_frame_options", &self.x_frame_options)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PreviewFrameView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PreviewFrameView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
