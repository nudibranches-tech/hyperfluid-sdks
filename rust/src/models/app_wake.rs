// this file is @generated
use super::wake_wait::WakeWait;

/// One attempt to wake an app: whether it serves, and if not, what the attempt met.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppWake {
    /// The app answered with something other than a 5xx: open it now.
    pub awake: bool,

    /// The status of the answer, absent when none came.
    pub status: Option<i32>,

    /// The address that was knocked on.
    pub url: Option<String>,

    pub waiting: Option<WakeWait>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppWake {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(awake: bool) -> Self {
        Self {
            awake,
            status: None,
            url: None,
            waiting: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppWake {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("awake")?;
        let field_1 = fields.optional("status")?;
        let field_2 = fields.optional("url")?;
        let field_3 = fields.optional("waiting")?;
        let rest = fields.rest()?;
        Ok(Self {
            awake: field_0,
            status: field_1,
            url: field_2,
            waiting: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppWake {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("awake", &self.awake)?;
        crate::models::codec::put_some(out, "status", &self.status)?;
        crate::models::codec::put_some(out, "url", &self.url)?;
        crate::models::codec::put_some(out, "waiting", &self.waiting)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppWake {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppWake {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
