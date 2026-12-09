// this file is @generated
use super::{observation_state::ObservationState, running_app::RunningApp};

/// What the live app says about the pinned release.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct Observation {
    pub app: Option<RunningApp>,

    /// What the app carries beyond the release (an init container, a secret
    /// mount, another env var or port).
    pub foreign: Vec<String>,

    pub observed_hash: Option<String>,

    /// The app reports Ready with an updated replica ready.
    pub ready: bool,

    pub state: ObservationState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl Observation {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(foreign: Vec<String>, ready: bool, state: impl Into<ObservationState>) -> Self {
        Self {
            app: None,
            foreign,
            observed_hash: None,
            ready,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for Observation {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("app")?;
        let field_1 = fields.required("foreign")?;
        let field_2 = fields.optional("observed_hash")?;
        let field_3 = fields.required("ready")?;
        let field_4 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            app: field_0,
            foreign: field_1,
            observed_hash: field_2,
            ready: field_3,
            state: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for Observation {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app", &self.app)?;
        out.put("foreign", &self.foreign)?;
        crate::models::codec::put_some(out, "observed_hash", &self.observed_hash)?;
        out.put("ready", &self.ready)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for Observation {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for Observation {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
