// this file is @generated
use super::{argocd_auto_sync_state::ArgocdAutoSyncState, argocd_pause_info::ArgocdPauseInfo};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdAutoSync {
    pub paused: Option<ArgocdPauseInfo>,

    pub prune: bool,

    pub self_heal: bool,

    pub state: ArgocdAutoSyncState,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdAutoSync {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(prune: bool, self_heal: bool, state: impl Into<ArgocdAutoSyncState>) -> Self {
        Self {
            paused: None,
            prune,
            self_heal,
            state: state.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdAutoSync {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("paused")?;
        let field_1 = fields.required("prune")?;
        let field_2 = fields.required("self_heal")?;
        let field_3 = fields.required("state")?;
        let rest = fields.rest()?;
        Ok(Self {
            paused: field_0,
            prune: field_1,
            self_heal: field_2,
            state: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdAutoSync {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "paused", &self.paused)?;
        out.put("prune", &self.prune)?;
        out.put("self_heal", &self.self_heal)?;
        out.put("state", &self.state)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdAutoSync {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdAutoSync {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
