// this file is @generated
use super::build_status::BuildStatus;

/// The Build of the commit a run pushed.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct RunTimelineBuild {
    pub finished_at: Option<chrono::DateTime<chrono::Utc>>,

    pub id: uuid::Uuid,

    /// Queued: `started_at` is when a runner took it.
    pub queued_at: chrono::DateTime<chrono::Utc>,

    pub started_at: Option<chrono::DateTime<chrono::Utc>>,

    pub status: BuildStatus,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RunTimelineBuild {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: uuid::Uuid,
        queued_at: chrono::DateTime<chrono::Utc>,
        status: impl Into<BuildStatus>,
    ) -> Self {
        Self {
            finished_at: None,
            id,
            queued_at,
            started_at: None,
            status: status.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for RunTimelineBuild {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("finished_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("queued_at")?;
        let field_3 = fields.optional("started_at")?;
        let field_4 = fields.required("status")?;
        let rest = fields.rest()?;
        Ok(Self {
            finished_at: field_0,
            id: field_1,
            queued_at: field_2,
            started_at: field_3,
            status: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RunTimelineBuild {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "finished_at", &self.finished_at)?;
        out.put("id", &self.id)?;
        out.put("queued_at", &self.queued_at)?;
        crate::models::codec::put_some(out, "started_at", &self.started_at)?;
        out.put("status", &self.status)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RunTimelineBuild {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RunTimelineBuild {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
