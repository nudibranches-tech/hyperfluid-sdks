// this file is @generated
use super::{
    argocd_application_detail::ArgocdApplicationDetail,
    argocd_unresolved_reason::ArgocdUnresolvedReason,
    container_app_argocd_state::ContainerAppArgocdState,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppArgocdResponse {
    pub application: Option<ArgocdApplicationDetail>,

    pub state: ContainerAppArgocdState,

    /// Name of the Argo CD application that tracks this app. Absent when none does.
    pub tracked_instance: Option<String>,

    pub unresolved_reason: Option<ArgocdUnresolvedReason>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppArgocdResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(state: impl Into<ContainerAppArgocdState>) -> Self {
        Self {
            application: None,
            state: state.into(),
            tracked_instance: None,
            unresolved_reason: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppArgocdResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("application")?;
        let field_1 = fields.required("state")?;
        let field_2 = fields.optional("tracked_instance")?;
        let field_3 = fields.optional("unresolved_reason")?;
        let rest = fields.rest()?;
        Ok(Self {
            application: field_0,
            state: field_1,
            tracked_instance: field_2,
            unresolved_reason: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppArgocdResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "application", &self.application)?;
        out.put("state", &self.state)?;
        crate::models::codec::put_some(out, "tracked_instance", &self.tracked_instance)?;
        crate::models::codec::put_some(out, "unresolved_reason", &self.unresolved_reason)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppArgocdResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppArgocdResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
