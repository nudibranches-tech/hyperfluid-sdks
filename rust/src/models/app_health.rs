// this file is @generated
use super::app_health_state::AppHealthState;

/// How the version in use runs, and since when it is down when its status says.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AppHealth {
    /// On `down`: when the app stopped being ready, as its status records it; absent when it
    /// records none (an app that is gone).
    pub since: Option<chrono::DateTime<chrono::Utc>>,

    pub state: AppHealthState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AppHealth {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<AppHealthState>) -> Self {
        Self {
            since: None,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AppHealth {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("since")?;
        let field_1 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            since: field_0,
            state: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AppHealth {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "since", &self.since)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AppHealth {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AppHealth {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
