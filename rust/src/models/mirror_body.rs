// this file is @generated
use super::mirror_image_body::MirrorImageBody;

/// The pre-sync of pinned images.
#[derive(Clone, Debug, PartialEq)]
pub struct MirrorBody {
    pub images: Vec<MirrorImageBody>,

    /// 5-field cron expression (UTC). Absent: the platform's default cadence.
    pub schedule: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MirrorBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(images: Vec<MirrorImageBody>) -> Self {
        Self {
            images,
            schedule: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `schedule`.
    #[must_use]
    pub fn schedule(mut self, schedule: impl Into<String>) -> Self {
        self.schedule = Some(Some(schedule.into()));
        self
    }

    /// Sends `schedule` as `null`, clearing it.
    #[must_use]
    pub fn clear_schedule(mut self) -> Self {
        self.schedule = Some(None);
        self
    }
}

impl crate::models::codec::Decode for MirrorBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("images")?;
        let field_1 = fields.nullable("schedule")?;
        let rest = fields.rest()?;
        Ok(Self {
            images: field_0,
            schedule: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MirrorBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("images", &self.images)?;
        crate::models::codec::put_some(out, "schedule", &self.schedule)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MirrorBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MirrorBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
