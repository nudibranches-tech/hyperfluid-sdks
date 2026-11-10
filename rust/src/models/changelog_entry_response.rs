// this file is @generated

/// One release note as tenants see it. Deliberately narrower than the stored
/// row: `published` is always true here, and `created_at`/`updated_at` are
/// authoring metadata that would only invite the console to display an edit
/// date instead of the release date.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ChangelogEntryResponse {
    /// Whether the calling user has already read this entry, on any browser.
    /// Always false for a service account, which has no read state.
    pub acknowledged: bool,

    /// False for entries that belong in the history without popping the
    /// what's-new dialog (a small patch note).
    pub announce: bool,

    pub body_markdown: String,

    /// Stable identity, and the console's "already seen" key — unchanged by
    /// edits to the body, so amending a note does not re-notify every user.
    pub id: uuid::Uuid,

    pub published_at: chrono::DateTime<chrono::Utc>,

    pub title: String,

    pub version: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ChangelogEntryResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        acknowledged: bool,
        announce: bool,
        body_markdown: impl Into<String>,
        id: uuid::Uuid,
        published_at: chrono::DateTime<chrono::Utc>,
        title: impl Into<String>,
        version: impl Into<String>,
    ) -> Self {
        Self {
            acknowledged,
            announce,
            body_markdown: body_markdown.into(),
            id,
            published_at,
            title: title.into(),
            version: version.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ChangelogEntryResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("acknowledged")?;
        let field_1 = fields.required("announce")?;
        let field_2 = fields.required("body_markdown")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("published_at")?;
        let field_5 = fields.required("title")?;
        let field_6 = fields.required("version")?;
        let rest = fields.rest()?;
        Ok(Self {
            acknowledged: field_0,
            announce: field_1,
            body_markdown: field_2,
            id: field_3,
            published_at: field_4,
            title: field_5,
            version: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ChangelogEntryResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("acknowledged", &self.acknowledged)?;
        out.put("announce", &self.announce)?;
        out.put("body_markdown", &self.body_markdown)?;
        out.put("id", &self.id)?;
        out.put("published_at", &self.published_at)?;
        out.put("title", &self.title)?;
        out.put("version", &self.version)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ChangelogEntryResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ChangelogEntryResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
