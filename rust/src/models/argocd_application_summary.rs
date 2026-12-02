// this file is @generated
use super::{
    argocd_auto_sync::ArgocdAutoSync, argocd_deployed_container_app::ArgocdDeployedContainerApp,
    argocd_health_status::ArgocdHealthStatus, argocd_operation_info::ArgocdOperationInfo,
    argocd_origin::ArgocdOrigin, argocd_read_only_reason::ArgocdReadOnlyReason,
    argocd_revision_locked_reason::ArgocdRevisionLockedReason,
    argocd_source_info::ArgocdSourceInfo, argocd_sync_status::ArgocdSyncStatus,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdApplicationSummary {
    pub app_namespace: Option<String>,

    pub auto_sync: ArgocdAutoSync,

    pub container_apps: Vec<ArgocdDeployedContainerApp>,

    pub health: ArgocdHealthStatus,

    /// Argo CD's instance name: `name`, or `<namespace>_<name>`.
    pub instance: String,

    pub name: String,

    pub operation: Option<ArgocdOperationInfo>,

    pub origin: ArgocdOrigin,

    pub read_only_reason: Option<ArgocdReadOnlyReason>,

    pub revision_locked_reason: Option<ArgocdRevisionLockedReason>,

    pub source: ArgocdSourceInfo,

    pub sync: ArgocdSyncStatus,

    /// Link to the application in the Argo CD UI.
    pub ui_url: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdApplicationSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        auto_sync: ArgocdAutoSync,
        container_apps: Vec<ArgocdDeployedContainerApp>,
        health: impl Into<ArgocdHealthStatus>,
        instance: impl Into<String>,
        name: impl Into<String>,
        origin: impl Into<ArgocdOrigin>,
        source: ArgocdSourceInfo,
        sync: impl Into<ArgocdSyncStatus>,
        ui_url: impl Into<String>,
    ) -> Self {
        Self {
            app_namespace: None,
            auto_sync,
            container_apps,
            health: health.into(),
            instance: instance.into(),
            name: name.into(),
            operation: None,
            origin: origin.into(),
            read_only_reason: None,
            revision_locked_reason: None,
            source,
            sync: sync.into(),
            ui_url: ui_url.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdApplicationSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("app_namespace")?;
        let field_1 = fields.required("auto_sync")?;
        let field_2 = fields.required("container_apps")?;
        let field_3 = fields.required("health")?;
        let field_4 = fields.required("instance")?;
        let field_5 = fields.required("name")?;
        let field_6 = fields.optional("operation")?;
        let field_7 = fields.required("origin")?;
        let field_8 = fields.optional("read_only_reason")?;
        let field_9 = fields.optional("revision_locked_reason")?;
        let field_10 = fields.required("source")?;
        let field_11 = fields.required("sync")?;
        let field_12 = fields.required("ui_url")?;
        let rest = fields.rest()?;
        Ok(Self {
            app_namespace: field_0,
            auto_sync: field_1,
            container_apps: field_2,
            health: field_3,
            instance: field_4,
            name: field_5,
            operation: field_6,
            origin: field_7,
            read_only_reason: field_8,
            revision_locked_reason: field_9,
            source: field_10,
            sync: field_11,
            ui_url: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdApplicationSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "app_namespace", &self.app_namespace)?;
        out.put("auto_sync", &self.auto_sync)?;
        out.put("container_apps", &self.container_apps)?;
        out.put("health", &self.health)?;
        out.put("instance", &self.instance)?;
        out.put("name", &self.name)?;
        crate::models::codec::put_some(out, "operation", &self.operation)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::put_some(out, "read_only_reason", &self.read_only_reason)?;
        crate::models::codec::put_some(
            out,
            "revision_locked_reason",
            &self.revision_locked_reason,
        )?;
        out.put("source", &self.source)?;
        out.put("sync", &self.sync)?;
        out.put("ui_url", &self.ui_url)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdApplicationSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdApplicationSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
