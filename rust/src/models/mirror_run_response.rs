// this file is @generated

/// Last run of a proxy's mirror warm-up.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct MirrorRunResponse {
    pub images_failed: i32,

    pub images_ok: i32,

    /// First failure of the run; absent when every image synced.
    pub last_error: Option<String>,

    pub last_run_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl MirrorRunResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        images_failed: i32,
        images_ok: i32,
        last_run_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            images_failed,
            images_ok,
            last_error: None,
            last_run_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for MirrorRunResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("images_failed")?;
        let field_1 = fields.required("images_ok")?;
        let field_2 = fields.optional("last_error")?;
        let field_3 = fields.required("last_run_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            images_failed: field_0,
            images_ok: field_1,
            last_error: field_2,
            last_run_at: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for MirrorRunResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("images_failed", &self.images_failed)?;
        out.put("images_ok", &self.images_ok)?;
        crate::models::codec::put_some(out, "last_error", &self.last_error)?;
        out.put("last_run_at", &self.last_run_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for MirrorRunResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for MirrorRunResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
