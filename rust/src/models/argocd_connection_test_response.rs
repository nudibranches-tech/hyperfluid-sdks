// this file is @generated
use super::{
    argocd_error_code::ArgocdErrorCode, argocd_project_warning::ArgocdProjectWarning,
    argocd_version_warning::ArgocdVersionWarning,
};

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdConnectionTestResponse {
    pub argo_version: Option<String>,

    pub error: Option<ArgocdErrorCode>,

    pub ok: bool,

    pub project_warnings: Vec<ArgocdProjectWarning>,

    pub tracking_method: Option<String>,

    pub version_warning: Option<ArgocdVersionWarning>,

    pub visible_applications: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdConnectionTestResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ok: bool,
        project_warnings: Vec<ArgocdProjectWarning>,
        visible_applications: i32,
    ) -> Self {
        Self {
            argo_version: None,
            error: None,
            ok,
            project_warnings,
            tracking_method: None,
            version_warning: None,
            visible_applications,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdConnectionTestResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("argo_version")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.required("ok")?;
        let field_3 = fields.required("project_warnings")?;
        let field_4 = fields.optional("tracking_method")?;
        let field_5 = fields.optional("version_warning")?;
        let field_6 = fields.required("visible_applications")?;
        let rest = fields.rest()?;
        Ok(Self {
            argo_version: field_0,
            error: field_1,
            ok: field_2,
            project_warnings: field_3,
            tracking_method: field_4,
            version_warning: field_5,
            visible_applications: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdConnectionTestResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "argo_version", &self.argo_version)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        out.put("ok", &self.ok)?;
        out.put("project_warnings", &self.project_warnings)?;
        crate::models::codec::put_some(out, "tracking_method", &self.tracking_method)?;
        crate::models::codec::put_some(out, "version_warning", &self.version_warning)?;
        out.put("visible_applications", &self.visible_applications)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdConnectionTestResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdConnectionTestResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
