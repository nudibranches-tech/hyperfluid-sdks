// this file is @generated
use super::source_sync_kind::SourceSyncKind;

/// One row of the sync history.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SourceSyncEvent {
    /// How many consecutive checks reported this same event.
    pub attempts: i32,

    pub commit_author: Option<String>,

    pub commit_message: Option<String>,

    pub entry_hash: Option<String>,

    /// Why a `failed` or `warning` event was recorded.
    pub error: Option<String>,

    pub first_seen_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    /// Image reference an `applied` event rolled out, or an `available` one
    /// found.
    pub image: Option<String>,

    pub kind: SourceSyncKind,

    pub last_seen_at: chrono::DateTime<chrono::Utc>,

    /// Image reference running before an `applied` event.
    pub previous_image: Option<String>,

    /// Commit the event is about, when there is one.
    pub revision: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SourceSyncEvent {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        attempts: i32,
        first_seen_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        kind: impl Into<SourceSyncKind>,
        last_seen_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            attempts,
            commit_author: None,
            commit_message: None,
            entry_hash: None,
            error: None,
            first_seen_at,
            id,
            image: None,
            kind: kind.into(),
            last_seen_at,
            previous_image: None,
            revision: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SourceSyncEvent {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("attempts")?;
        let field_1 = fields.optional("commit_author")?;
        let field_2 = fields.optional("commit_message")?;
        let field_3 = fields.optional("entry_hash")?;
        let field_4 = fields.optional("error")?;
        let field_5 = fields.required("first_seen_at")?;
        let field_6 = fields.required("id")?;
        let field_7 = fields.optional("image")?;
        let field_8 = fields.required("kind")?;
        let field_9 = fields.required("last_seen_at")?;
        let field_10 = fields.optional("previous_image")?;
        let field_11 = fields.optional("revision")?;
        let rest = fields.rest()?;
        Ok(Self {
            attempts: field_0,
            commit_author: field_1,
            commit_message: field_2,
            entry_hash: field_3,
            error: field_4,
            first_seen_at: field_5,
            id: field_6,
            image: field_7,
            kind: field_8,
            last_seen_at: field_9,
            previous_image: field_10,
            revision: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SourceSyncEvent {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("attempts", &self.attempts)?;
        crate::models::codec::put_some(out, "commit_author", &self.commit_author)?;
        crate::models::codec::put_some(out, "commit_message", &self.commit_message)?;
        crate::models::codec::put_some(out, "entry_hash", &self.entry_hash)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("first_seen_at", &self.first_seen_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "image", &self.image)?;
        out.put("kind", &self.kind)?;
        out.put("last_seen_at", &self.last_seen_at)?;
        crate::models::codec::put_some(out, "previous_image", &self.previous_image)?;
        crate::models::codec::put_some(out, "revision", &self.revision)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SourceSyncEvent {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SourceSyncEvent {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
